import { describe, expect, it } from 'vitest';
import { matchPath } from 'react-router';
import { LIBRARY_SECTIONS } from '@/data/music/library';
import { pages } from '@/pageRegistry';
import { chromePaths, libraryPath } from './nav';

const registered = (path: string) => pages.some((page) => matchPath(page.path, path) !== null);

describe('shell destinations', () => {
  it.each(chromePaths)('%s has a registered page', (path) => {
    expect(registered(path), `no route for ${path}`).toBe(true);
  });

  it.each(Object.keys(LIBRARY_SECTIONS))('library section %s has a registered page', (section) => {
    const path = libraryPath(section);
    expect(registered(path), `no route for ${path}`).toBe(true);
  });
});
