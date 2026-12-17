/**
 * Fixed destinations of the shell chrome. Kept in one place so the sidebar, the
 * mobile bar and the route table cannot drift: `nav.test.ts` checks each of
 * these against `pageRegistry`, so a link that would land on nothing fails the
 * suite instead of shipping.
 */
export const HOME_PATH = '/home';
export const NEW_PATH = '/new';
export const SEARCH_PATH = '/search';
export const SETTINGS_PATH = '/settings';
export const EXTENSION_PATH = '/extension';
export const SPOTIFY_PATH = '/spotify';
export const PLAYLISTS_PATH = '/library/playlists';

export const libraryPath = (section: string): string => `/library/${section}`;

export const chromePaths: readonly string[] = [
  HOME_PATH,
  NEW_PATH,
  SEARCH_PATH,
  SETTINGS_PATH,
  EXTENSION_PATH,
  SPOTIFY_PATH,
  PLAYLISTS_PATH,
];
