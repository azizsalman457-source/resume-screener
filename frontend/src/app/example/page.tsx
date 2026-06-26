import Link from "next/link";
import styles from "../page.module.css";

export default function ExamplePage() {
  return (
    <div className={styles.page}>
      <main className={styles.main}>
        <div className={styles.intro}>
          <p className={styles.kicker}>Example</p>
          <h1>Another route</h1>
          <p>
            This page lives at{" "}
            <code className={styles.code}>/example</code> because the file is{" "}
            <code className={styles.code}>src/app/example/page.tsx</code>.
          </p>
        </div>
        <div className={styles.ctas}>
          <Link className={styles.primary} href="/">
            Back home
          </Link>
        </div>
      </main>
    </div>
  );
}
