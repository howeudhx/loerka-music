import { Navigate, type RouteObject } from 'react-router';
import { extensionPage, notFound, pageElement, pages, type PageRoute } from '@/pageRegistry';
import { AppShell } from '@/shell/AppShell';

/** The registry entry for a literal route path; throws at import time if a page is removed from the registry. */
function routeFor(path: string): PageRoute {
  const page = pages.find((entry) => entry.path === path);
  if (!page) throw new Error(`No page registered for ${path}`);
  return page;
}

export const routes: RouteObject[] = [
  {
    element: <AppShell />,
    children: [
      { index: true, element: <Navigate to="/home" replace /> },
      { path: '/home', element: pageElement(routeFor('/home')) },
      { path: '/new', element: pageElement(routeFor('/new')) },
      { path: '/search', element: pageElement(routeFor('/search')) },
      { path: '/album/:id', element: pageElement(routeFor('/album/:id')) },
      { path: '/artist/:id', element: pageElement(routeFor('/artist/:id')) },
      { path: '/playlist/:id', element: pageElement(routeFor('/playlist/:id')) },
      { path: '/browse/:id', element: pageElement(routeFor('/browse/:id')) },
      { path: '/library/:section', element: pageElement(routeFor('/library/:section')) },
      { path: '/spotify', element: pageElement(routeFor('/spotify')) },
      { path: '/spotify/playlist/:id', element: pageElement(routeFor('/spotify/playlist/:id')) },
      { path: '/settings', element: pageElement(routeFor('/settings')) },
      { path: '/settings/discord', element: pageElement(routeFor('/settings/discord')) },
      { path: '/settings/listen-together', element: pageElement(routeFor('/settings/listen-together')) },
      { path: '/invite/:code', element: pageElement(routeFor('/invite/:code')) },
      { path: '/extension', element: pageElement(extensionPage) },
      { path: '/debug', element: pageElement(routeFor('/debug')) },
      { path: notFound.path, element: pageElement(notFound) },
    ],
  },
];
