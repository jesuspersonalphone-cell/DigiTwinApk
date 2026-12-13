import "./globals.css";
import type { ReactNode } from "react";

export const metadata = {
  title: "DigiTwin",
  description: "AI personal execution assistant",
};

export default function RootLayout({ children }: { children: ReactNode }) {
  return (
    <html lang="en">
      <body className="min-h-screen bg-slate-50 text-slate-900">
        <header className="border-b bg-white">
          <div className="mx-auto flex max-w-5xl items-center justify-between px-6 py-4">
            <a href="/" className="font-bold">DigiTwin</a>
            <nav className="flex gap-4 text-sm">
              <a href="/">Home</a>
              <a href="/agents">Agents</a>
              <a href="/radar">Radar</a>
              <a href="/tasks">Tasks</a>
            </nav>
          </div>
        </header>
        <main className="mx-auto max-w-5xl px-6 py-10">{children}</main>
      </body>
    </html>
  );
}
