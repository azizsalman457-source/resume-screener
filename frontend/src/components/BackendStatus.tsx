"use client";

import { useEffect, useState } from "react";
import { apiUrl } from "@/lib/api";
import styles from "./BackendStatus.module.css";

type State =
  | { kind: "loading" }
  | { kind: "ok"; status: number }
  | { kind: "error"; message: string };

export function BackendStatus() {
  const [state, setState] = useState<State>({ kind: "loading" });

  useEffect(() => {
    let cancelled = false;

    async function ping() {
      try {
        const res = await fetch(apiUrl("/api/job/1"), {
          method: "GET",
          cache: "no-store",
        });
        if (cancelled) return;
        setState({ kind: "ok", status: res.status });
      } catch (e) {
        if (cancelled) return;
        const message = e instanceof Error ? e.message : "Request failed";
        setState({ kind: "error", message });
      }
    }

    void ping();
    return () => {
      cancelled = true;
    };
  }, []);

  if (state.kind === "loading") {
    return (
      <p className={styles.panel} data-testid="backend-status">
        <span className={styles.label}>Backend</span> Checking…
      </p>
    );
  }

  if (state.kind === "error") {
    return (
      <p className={`${styles.panel} ${styles.bad}`} data-testid="backend-status">
        <span className={styles.label}>Backend</span> Not reachable ({state.message}).
        Start the API on port 8080 and ensure <code className={styles.code}>BACKEND_URL</code>{" "}
        in <code className={styles.code}>next.config.ts</code> matches.
      </p>
    );
  }

  const ok =
    state.status === 200 ||
    state.status === 404 ||
    state.status === 400;

  return (
    <p
      className={`${styles.panel} ${ok ? styles.good : styles.warn}`}
      data-testid="backend-status"
    >
      <span className={styles.label}>Backend</span>{" "}
      {ok
        ? `Reachable (GET /api/job/1 → HTTP ${state.status}).`
        : `Unexpected HTTP ${state.status}.`}
    </p>
  );
}
