/**
 * Browser calls use same-origin `/api/...`; Next.js rewrites those to the Spring
 * server (see `BACKEND_URL` in `next.config.ts`).
 */
export function apiUrl(path: string): string {
  const p = path.startsWith("/") ? path : `/${path}`;
  if (!p.startsWith("/api")) {
    throw new Error(`apiUrl paths must start with /api, got: ${path}`);
  }
  return p;
}
