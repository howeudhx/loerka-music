import { readFileSync } from 'node:fs';
import { fileURLToPath, URL } from 'node:url';
import tailwindcss from '@tailwindcss/vite';
import react from '@vitejs/plugin-react';
import { defineConfig } from 'vite';

/**
 * The repository root is the Gradle build, so it has no app of its own. This
 * config serves the web client in `web/app` for the workspace preview, with the
 * same plugins, alias and worker settings as `web/app/vite.config.ts` — that
 * file stays the one the app itself is built with.
 */
function devExtensionId(): string {
  try {
    return readFileSync(new URL('./web/extension/dev-key/extension-id.txt', import.meta.url), 'utf8').trim();
  } catch {
    return '';
  }
}

export default defineConfig({
  root: fileURLToPath(new URL('./web/app', import.meta.url)),
  plugins: [react(), tailwindcss()],
  define: { DEV_EXTENSION_ID: JSON.stringify(devExtensionId()) },
  resolve: {
    alias: { '@': fileURLToPath(new URL('./web/app/src', import.meta.url)) },
  },
  optimizeDeps: { exclude: ['essentia.js'] },
  worker: { format: 'es' },
  server: {
    host: '0.0.0.0',
    port: 3000,
    strictPort: true,
    allowedHosts: true,
  },
});
