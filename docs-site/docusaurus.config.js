/** @type {import('@docusaurus/types').Config} */
const config = {
  title: 'ShopAPI',
  url: 'https://minilyap.github.io',
  baseUrl: '/java-app/',
  trailingSlash: true,
  onBrokenLinks: 'throw',
  i18n: {
    defaultLocale: 'ru',
    locales: ['ru'],
  },
  presets: [
    [
      'classic',
      {
        docs: {
          routeBasePath: '/',
          sidebarPath: './sidebars.js',
        },
        blog: false,
      },
    ],
  ],
  themeConfig: {
    navbar: {
      title: 'ShopAPI',
      items: [
        {
          href: 'https://github.com/MinIlyap/java-app',
          label: 'GitHub',
          position: 'right',
        },
      ],
    },
  },
};

module.exports = config;
