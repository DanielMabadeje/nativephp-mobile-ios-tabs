# NativePHP Mobile — iOS-style Tabs for Android

A small NativePHP Mobile plugin that gives Android the same floating, translucent,
tinted bottom tab bar as iOS's system `TabView` / Liquid Glass chrome. iOS is left
untouched so it keeps its native Liquid Glass tab bar.

## Installation

```bash
composer require danielmabadeje/nativephp-mobile-ios-tabs
php artisan vendor:publish --tag=nativephp-plugins-provider
php artisan native:plugin:register danielmabadeje/nativephp-mobile-ios-tabs
php artisan native:plugin:list
```

Then rebuild your app with `php artisan native:run android`.

## Usage

Apply the presenter to the `TabBar` returned by your layout:

```php
use DanielMabadeje\NativephpMobileIosTabs\IosTabsServiceProvider;
use Native\Mobile\Edge\Layouts\TabsLayout;
use Native\Mobile\Edge\Layouts\Builders\TabBar;

class PlayerLayout extends TabsLayout
{
    public function tabBar(NativeComponent $component): ?TabBar
    {
        return IosTabsServiceProvider::apply(
            TabBar::make()
                ->activeColor('#0F8A1F')
                ->textColor('#7A8280')
                ->labelVisibility('labeled')
        );
    }
}
```

`IosTabsServiceProvider::apply()` is a no-op on iOS — it only registers the
Android presentation (`nsa:ios-tabs`).

### Configuration overrides

```php
IosTabsServiceProvider::apply($bar, [
    'activeColor' => '#0F8A1F',
    'darkActiveColor' => '#66C083',
    'inactiveColor' => '#7A8280',
    'darkInactiveColor' => '#BCC8BE',
]);
```

Colors are CSS `#RRGGBB` / `#RRGGBBAA` hex values. Dark mode colors are chosen
automatically from the system appearance when no override is supplied.

## What it renders

- Rounded floating capsule with a soft bottom inset and elevation.
- Tinted pill behind the selected tab, muted icons and labels otherwise.
- Badges and news dots are preserved; taps activate the matching tab.

## License

MIT.
