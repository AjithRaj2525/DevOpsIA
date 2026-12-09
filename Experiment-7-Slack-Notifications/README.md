In Slack: api.slack.com/apps > Create New App > Paste a manifest > YAML tab. Paste this, then Incoming
Webhooks > Add New Webhook to Workspace to get the URL.

display_information:
  name: Docker Notifier
features:
  bot_user:
    display_name: Docker Notifier
    always_online: false
oauth_config:
  scopes:
    bot:
      - incoming-webhook
settings:
  org_deploy_enabled: false
  socket_mode_enabled: false
  token_rotation_enabled: false

  
## .env file : 
SLACK_WEBHOOK_URL= WebHook URL
