import { Menu, Search } from 'lucide-react';
import { useState } from 'react';
import { useLocation, useNavigate } from 'react-router';
import { PrefetchLink } from '@/components/PrefetchLink';
import { LogoMark } from '@/components/icons/LogoMark';
import { useUi } from '@/state/ui';
import { HOME_PATH, SEARCH_PATH } from './nav';

/** Below 484px the sidebar folds into this bar and a drawer (report §11). */
export function MobileTopBar() {
  const drawerOpen = useUi((s) => s.drawerOpen);
  const setDrawerOpen = useUi((s) => s.setDrawerOpen);
  const location = useLocation();
  const navigate = useNavigate();
  const [query, setQuery] = useState('');
  const onSearchPage = location.pathname === SEARCH_PATH;

  return (
    <header className="hidden max-sm:absolute max-sm:inset-x-0 max-sm:top-0 max-sm:z-(--z-web-chrome) max-sm:grid max-sm:h-(--mobile-top-bar-height) max-sm:grid-cols-[44px_1fr_44px] max-sm:items-center max-sm:gap-2 max-sm:px-3.5 max-sm:glass-material">
      <button
        type="button"
        className="grid size-11 place-items-center rounded-full"
        aria-label="Open menu"
        aria-expanded={drawerOpen}
        aria-controls="app-sidebar"
        onClick={() => setDrawerOpen(true)}
      >
        <Menu size={22} strokeWidth={2} />
      </button>
      {onSearchPage ? (
        <PrefetchLink to={HOME_PATH} className="col-span-2 inline-flex items-center gap-1.5 justify-self-center type-[700_16px/20px]" aria-label="Home" onClick={() => setDrawerOpen(false)}>
          <LogoMark size={20} className="text-primary" />
          <span>BitChord</span>
        </PrefetchLink>
      ) : (
        <form
          role="search"
          className="relative col-span-2 flex items-center"
          onSubmit={(e) => {
            e.preventDefault();
            const q = query.trim();
            navigate(q ? `${SEARCH_PATH}?q=${encodeURIComponent(q)}` : SEARCH_PATH);
          }}
        >
          <Search size={15} strokeWidth={2.4} className="pointer-events-none absolute left-2.5 text-secondary" aria-hidden="true" />
          <input
            type="text"
            enterKeyHint="search"
            value={query}
            onChange={(e) => setQuery(e.target.value)}
            placeholder="Artists, Songs, Lyrics, and More"
            aria-label="Search"
            autoComplete="off"
            spellCheck={false}
            className="h-[38px] w-full rounded-pill border border-search-border bg-page pr-10 pl-7 type-body text-primary placeholder:text-tertiary [&::-webkit-search-cancel-button]:hidden"
          />
          <button
            type="submit"
            aria-label="Search"
            className="absolute right-1 grid size-[30px] place-items-center rounded-full text-secondary"
          >
            <Search size={16} strokeWidth={2.4} aria-hidden="true" />
          </button>
        </form>
      )}
    </header>
  );
}
