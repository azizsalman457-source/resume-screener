import Link from "next/link";
import { BackendStatus } from "@/components/BackendStatus";
import styles from "./page.module.css";

export default function Home() {
  return (
    <div className={styles.page}>
      <main className={styles.main}>
        <div className={styles.intro}>
          <p className={styles.kicker}>Resume screener</p>
          <h1>Frontend is running</h1>
          <p>
            API calls go to the same origin under{" "}
            <code className={styles.code}>/api/...</code>; Next.js proxies them to
            the Spring server (default <code className={styles.code}>http://localhost:8080</code>
            , override with <code className={styles.code}>BACKEND_URL</code>).
          </p>
          <BackendStatus />
        </div>
        <div className={styles.ctas}>
          <Link className={styles.primary} href="/example">
            Example route
          </Link>
          <a
            className={styles.secondary}
            href="https://nextjs.org/docs/app/building-your-application/routing"
            target="_blank"
            rel="noopener noreferrer"
          >
            Next.js routing docs
          </a>
        </div>
      </main>
    </div>
  );
}
