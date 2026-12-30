<?php

namespace DanielMabadeje\NativephpMobileIosTabs;

use Illuminate\Support\ServiceProvider;
use Native\Mobile\Edge\Layouts\Builders\TabBar;
use Native\Mobile\Facades\System;

class IosTabsServiceProvider extends ServiceProvider
{
    /**
     * Identifier of the Android presenter registered by this plugin.
     */
    public const PRESENTATION_ID = 'nsa:ios-tabs';

    public function register(): void
    {
        //
    }

    public function boot(): void
    {
        //
    }

    /**
     * Apply the iOS-style floating tab bar on Android while leaving iOS's
     * own system TabView / Liquid Glass chrome untouched.
     *
     * @param  array<string, mixed>  $configuration
     */
    public static function apply(TabBar $bar, array $configuration = []): TabBar
    {
        if (! System::isAndroid()) {
            return $bar;
        }

        return $bar->presentation(self::PRESENTATION_ID, array_merge([
            'activeColor' => '#0F8A1F',
            'darkActiveColor' => '#66C083',
            'inactiveColor' => '#7A8280',
            'darkInactiveColor' => '#BCC8BE',
        ], $configuration));
    }
}
