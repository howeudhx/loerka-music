import { ChevronRight } from 'lucide-react';
import { PageHeader } from '@/components/PageHeader';
import { PrefetchLink } from '@/components/PrefetchLink';
import { useDiscord } from '@/extension/useDiscord';
import { DiscordIntegration, DiscordSettings } from './IntegrationSettings';
import { settingsUi } from './settingsStyles';

/** Discord rich presence (DiscordScreen on the phone): the account, then how the card reads. */
export default function DiscordSettingsPage() {
  const status = useDiscord();
  return (
    <div className={settingsUi.centered}>
      <PageHeader title="Discord" />
      <div className={settingsUi.body}>
        <section className={settingsUi.group}>
          <div className={settingsUi.integrationPlain}>
            <span className={settingsUi.integrationName}>Account</span>
            <DiscordIntegration />
          </div>
        </section>
        {status.state === 'ready' && !status.discord.connected && (
          <p className={settingsUi.footer}>
            Connect opens a page from the extension that reads your Discord session from a discord.com tab. The web player never
            sees it. This uses your account’s own token, which Discord’s terms don’t allow.
          </p>
        )}
        <section className={settingsUi.group}>
          <PrefetchLink
            to="/settings/listen-together"
            className={`${settingsUi.integrationPlain} ${settingsUi.linkRow}`}
          >
            <span className={settingsUi.integrationName}>Listen Together</span>
            <span className={settingsUi.value}>
              <ChevronRight size={16} />
            </span>
          </PrefetchLink>
        </section>
        <h2 className={settingsUi.sectionHeader}>Presence</h2>
        {status.state === 'ready' && status.discord.connected ? (
          <DiscordSettings />
        ) : (
          <section className={settingsUi.group}>
            <div className={settingsUi.integrationPlain}>
              <span className={settingsUi.integrationName}>Show what you’re playing</span>
              <span className={settingsUi.value}>
                {status.state === 'ready' && !status.discord.available
                  ? 'Not in this build of the extension'
                  : 'Connect Discord to show what you’re playing'}
              </span>
            </div>
          </section>
        )}
      </div>
    </div>
  );
}
