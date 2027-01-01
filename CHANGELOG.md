## [1.9.0-dev.12](https://github.com/franticg33k/morphe-patches/compare/v1.9.0-dev.11...v1.9.0-dev.12) (2027-01-01)

### 🐛 Bug Fixes

* **roaming:** bypass ColorOS APK signature check at startup ([b831e82](https://github.com/franticg33k/morphe-patches/commit/b831e8252638e80fb9bca4dea117f4529548e364))

## [1.9.0-dev.11](https://github.com/franticg33k/morphe-patches/compare/v1.9.0-dev.10...v1.9.0-dev.11) (2027-01-01)

### 🐛 Bug Fixes

* **roaming:** add non-ColorOS launch compatibility ([0daddb5](https://github.com/franticg33k/morphe-patches/commit/0daddb5622cd174108c34334713cc6db83faa7ac))

## [1.9.0-dev.10](https://github.com/franticg33k/morphe-patches/compare/v1.9.0-dev.9...v1.9.0-dev.10) (2026-12-31)

### ✨ New Features

* **roaming:** implement ads, analytics and client-side data patches ([0cdc7db](https://github.com/franticg33k/morphe-patches/commit/0cdc7db9414e1d0638ed40f307f2bea1a52eb92d))

## [1.9.0-dev.9](https://github.com/franticg33k/morphe-patches/compare/v1.9.0-dev.8...v1.9.0-dev.9) (2026-12-30)

### 🐛 Bug Fixes

* **ludosuperstar:** bypass forced update popup ([2ad7c50](https://github.com/franticg33k/morphe-patches/commit/2ad7c504120b8f284e357a042423219c2b056a9c))
* **ludosuperstar:** pin supported app version ([972caee](https://github.com/franticg33k/morphe-patches/commit/972caeefc8b3e6f353364b82a38449ecd300017a))

## [1.9.0-dev.8](https://github.com/franticg33k/morphe-patches/compare/v1.9.0-dev.7...v1.9.0-dev.8) (2026-12-30)

### ✨ New Features

* **ludosuperstar:** add ad, analytics and GM tool patches ([df23f0a](https://github.com/franticg33k/morphe-patches/commit/df23f0a52e8e082293fe3d5b23c63cd268267abd))

## [1.9.0-dev.7](https://github.com/franticg33k/morphe-patches/compare/v1.9.0-dev.6...v1.9.0-dev.7) (2026-12-30)

### 🐛 Bug Fixes

* **marriage:** re-pin ad reward site for 2.8.58 ([e78b0be](https://github.com/franticg33k/morphe-patches/commit/e78b0bef7f86c6dd156560f48b78a5a5de58f0b6))

## [1.9.0-dev.6](https://github.com/franticg33k/morphe-patches/compare/v1.9.0-dev.5...v1.9.0-dev.6) (2026-12-29)

### ✨ New Features

* **providepro:** add premium, ads and analytics patches ([b066439](https://github.com/franticg33k/morphe-patches/commit/b066439011983f1fc8bd5569e6f96705f9acd7ce))

## [1.9.0-dev.5](https://github.com/franticg33k/morphe-patches/compare/v1.9.0-dev.4...v1.9.0-dev.5) (2026-12-22)

### 🐛 Bug Fixes

* **daraz:** splash guard isAd invoke register count 2->1 (VerifyError) ([914637c](https://github.com/franticg33k/morphe-patches/commit/914637cd38cc743c078605bf9b43f70f8a57d4ac))

## [1.9.0-dev.4](https://github.com/franticg33k/morphe-patches/compare/v1.9.0-dev.3...v1.9.0-dev.4) (2026-12-22)

### 🐛 Bug Fixes

* **daraz:** remove tile-A experiment; listings price-swap deferred ([e7dfbec](https://github.com/franticg33k/morphe-patches/commit/e7dfbecb9b2f5ace274c9cd10e860ef292952cb8))

## [1.9.0-dev.3](https://github.com/franticg33k/morphe-patches/compare/v1.9.0-dev.2...v1.9.0-dev.3) (2026-12-22)

### 🐛 Bug Fixes

* **daraz:** drop listings tile price-swap (compiler quirk); ship ads+QoL+SRP+PDP ([1f0701f](https://github.com/franticg33k/morphe-patches/commit/1f0701f43c0a812bb18bb1374f65b7880262cd6e))

## [1.9.0-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.9.0-dev.1...v1.9.0-dev.2) (2026-12-22)

### 🐛 Bug Fixes

* **daraz:** chain .method off the object fricam-style in price-swap patches ([d0f8018](https://github.com/franticg33k/morphe-patches/commit/d0f801860f0b6be4e614fa10c9429ed91204953c))
* **daraz:** drop returnType from price-swap fingerprints; import AccessFlags in QoL ([87bfaec](https://github.com/franticg33k/morphe-patches/commit/87bfaec99e757c215faa32849dfcd3db40ba0152))
* **daraz:** move price-swap patches into the compiling QoL file ([74f985e](https://github.com/franticg33k/morphe-patches/commit/74f985e508f15c3cfe5b36a28744054a821cbb9c))
* **daraz:** one real-price swap patch per component, QoL-shaped .method reads ([be8d198](https://github.com/franticg33k/morphe-patches/commit/be8d198b2f8cd08f4eccaa7ae769fd4f86d6ddc0))
* **daraz:** price-swap patches in their own clean file ([1eae888](https://github.com/franticg33k/morphe-patches/commit/1eae8883984c9cce37ffbb66b1d5b602d20c8b18))
* **daraz:** quote defining-class args in chained price swaps ([cb670c2](https://github.com/franticg33k/morphe-patches/commit/cb670c2190af26950000f5295b0630cc9fbcebb8))
* **daraz:** rename price-swap fingerprints (name-keyed resolution quirk) ([2815a64](https://github.com/franticg33k/morphe-patches/commit/2815a6449d8e1de2a140ee2cea854633036d64f5))
* **daraz:** restore returnType V on price-swap fingerprints (fricam shape) ([0ee7ef3](https://github.com/franticg33k/morphe-patches/commit/0ee7ef3dc2fdf7bb20748506b5d33180d7497d4e))

## [1.9.0-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.8.3-dev.2...v1.9.0-dev.1) (2026-12-22)

### 🐛 Bug Fixes

* **daraz:** keep patch context in scope for .method in price-swap loop ([b2b9d65](https://github.com/franticg33k/morphe-patches/commit/b2b9d65e8365148f999e9926809ec95c642af58c))
* **daraz:** read .method on direct object refs in price-swap patch ([bcd3177](https://github.com/franticg33k/morphe-patches/commit/bcd3177d1b9d239da9cd95c77a22a538cf9e9a29))
* **daraz:** read .method via val assignments in price-swap patch ([253f8af](https://github.com/franticg33k/morphe-patches/commit/253f8afe641418a97b7f5a7709b5513da890b858))
* **daraz:** type price-swap helper as MutableMethod for the real patcher API ([378261f](https://github.com/franticg33k/morphe-patches/commit/378261f17be2172d8c8d009a948ad33fd7088149))

### ✨ New Features

* **daraz:** add ad-removal, QoL and real-price patches ([bc541b8](https://github.com/franticg33k/morphe-patches/commit/bc541b8305c16d1b1a4d40b84c2c1131a0e34500))

## [1.8.3-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.8.3-dev.1...v1.8.3-dev.2) (2026-12-20)

### 🚀 Updated App Support

* **atlasphoto:** support Atlas Photo 2.9.5 ([d46d975](https://github.com/franticg33k/morphe-patches/commit/d46d9759e9d5478ab3149027ffb330bb11834f63))
* **byair:** support byAir 2.45.0 ([5ef1fd3](https://github.com/franticg33k/morphe-patches/commit/5ef1fd366784a73f5d2f927141da54a20b6aa9ea))
* **jellywatch:** support JellyWatch Admin 2.0.REV-1774 ([d317028](https://github.com/franticg33k/morphe-patches/commit/d31702858cbb3d1ae04f4099c7ea6d5d26b86dba))
* **monitorcontrol:** support Monitor & Control 3.1.1 ([5f0fa04](https://github.com/franticg33k/morphe-patches/commit/5f0fa0475e1de836e4e1da7daa5733acb430056a))

## [1.8.3-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.8.2...v1.8.3-dev.1) (2026-12-19)

### 🐛 Bug Fixes

* **tools:** select the matching bundle when generating patches-list ([54f7e13](https://github.com/franticg33k/morphe-patches/commit/54f7e13a65802d4aff4ce45361c6561d46a3a030))

## [1.8.2](https://github.com/franticg33k/morphe-patches/compare/v1.8.1...v1.8.2) (2026-12-18)

### 🐛 Bug Fixes

* **nativecamera:** use const/16 for premium setter argument ([e2f14a8](https://github.com/franticg33k/morphe-patches/commit/e2f14a85bbc49cd27feb738af6ee9c4caa804fa3))
* **nostalgiatv:** match startPaywallActivity without inline string ([0bb6176](https://github.com/franticg33k/morphe-patches/commit/0bb61766530a14476e5357d2a88a9718d1a2d254))
* **tools:** fail patch.py when patches did not apply ([02cf318](https://github.com/franticg33k/morphe-patches/commit/02cf318c3766f5a19933225e70519534f950eb1b))

### 🚀 Updated App Support

* **fricam:** support Fricam 1.8.5 ([d5cc9d9](https://github.com/franticg33k/morphe-patches/commit/d5cc9d9a07334d2ea4c066bea2643dcc02c266ba))
* **jellywatch:** support JellyWatch Admin 2.0.REV-1773 ([6aeb2ea](https://github.com/franticg33k/morphe-patches/commit/6aeb2ea522d27d61ff5d0588cb8538536723acd2))
* **jellywatchtv:** support JellyWatch TV 1.0.REV-1280 ([ec1abdb](https://github.com/franticg33k/morphe-patches/commit/ec1abdbde78ebcb341e23c630934b70190c49875))
* **nativecamera:** support Native Camera 1.4.8 ([f196df3](https://github.com/franticg33k/morphe-patches/commit/f196df3aa6f7861d6407d6abf5c81d63b4f51926))
* **nostalgiatv:** support NostalgiaTV 0.11.6 ([79e8b89](https://github.com/franticg33k/morphe-patches/commit/79e8b89759690c381ed622d5f909d18cb5669edd))

## [1.8.2-dev.3](https://github.com/franticg33k/morphe-patches/compare/v1.8.2-dev.2...v1.8.2-dev.3) (2026-12-18)

### 🐛 Bug Fixes

* **nostalgiatv:** match startPaywallActivity without inline string ([0bb6176](https://github.com/franticg33k/morphe-patches/commit/0bb61766530a14476e5357d2a88a9718d1a2d254))

### 🚀 Updated App Support

* **nostalgiatv:** support NostalgiaTV 0.11.6 ([79e8b89](https://github.com/franticg33k/morphe-patches/commit/79e8b89759690c381ed622d5f909d18cb5669edd))

## [1.8.2-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.8.2-dev.1...v1.8.2-dev.2) (2026-12-18)

### 🐛 Bug Fixes

* **nativecamera:** use const/16 for premium setter argument ([e2f14a8](https://github.com/franticg33k/morphe-patches/commit/e2f14a85bbc49cd27feb738af6ee9c4caa804fa3))
* **tools:** fail patch.py when patches did not apply ([02cf318](https://github.com/franticg33k/morphe-patches/commit/02cf318c3766f5a19933225e70519534f950eb1b))

### 🚀 Updated App Support

* **jellywatch:** support JellyWatch Admin 2.0.REV-1773 ([6aeb2ea](https://github.com/franticg33k/morphe-patches/commit/6aeb2ea522d27d61ff5d0588cb8538536723acd2))
* **jellywatchtv:** support JellyWatch TV 1.0.REV-1280 ([ec1abdb](https://github.com/franticg33k/morphe-patches/commit/ec1abdbde78ebcb341e23c630934b70190c49875))
* **nativecamera:** support Native Camera 1.4.8 ([f196df3](https://github.com/franticg33k/morphe-patches/commit/f196df3aa6f7861d6407d6abf5c81d63b4f51926))

## [1.8.2-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.8.1...v1.8.2-dev.1) (2026-12-18)

### 🚀 Updated App Support

* **fricam:** support Fricam 1.8.5 ([d5cc9d9](https://github.com/franticg33k/morphe-patches/commit/d5cc9d9a07334d2ea4c066bea2643dcc02c266ba))

## [1.8.1](https://github.com/franticg33k/morphe-patches/compare/v1.8.0...v1.8.1) (2026-12-01)

### 🐛 Bug Fixes

* **ci:** keep semantic-release on 25.x for release workflow ([63cf7bc](https://github.com/franticg33k/morphe-patches/commit/63cf7bc24e784c55eb92d21e21e931dd75931e37))

## [1.8.1-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.8.0...v1.8.1-dev.1) (2026-12-01)

### 🐛 Bug Fixes

* **ci:** keep semantic-release on 25.x for release workflow ([63cf7bc](https://github.com/franticg33k/morphe-patches/commit/63cf7bc24e784c55eb92d21e21e931dd75931e37))

## [1.8.0](https://github.com/franticg33k/morphe-patches/compare/v1.7.2...v1.8.0) (2026-12-01)

### 🐛 Bug Fixes

* **ci:** keep semantic-release on 25.x for release workflow ([06882bb](https://github.com/franticg33k/morphe-patches/commit/06882bbb3a18790cda368323cd6d93b32d4772fd))
* **karobar:** re-anchor premium unlock on 7.9.0 ([513f41d](https://github.com/franticg33k/morphe-patches/commit/513f41d57859978280e890913ec7d31c2cc8d9b3))

### ✨ New Features

* **monitorcontrol:** add ZV-E10 support patch for 3.1.0 ([115699f](https://github.com/franticg33k/morphe-patches/commit/115699f7a086abda9f09f351be05eb7b0614540f))
* **monitorcontrol:** unlock premium features on 3.1.0 ([da9e224](https://github.com/franticg33k/morphe-patches/commit/da9e224822b7245464f538417e4b8a02a5556426))

## [1.8.0-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.8.0-dev.1...v1.8.0-dev.2) (2026-11-29)

### ✨ New Features

* **monitorcontrol:** add ZV-E10 support patch for 3.1.0 ([115699f](https://github.com/franticg33k/morphe-patches/commit/115699f7a086abda9f09f351be05eb7b0614540f))

## [1.8.0-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.7.3-dev.1...v1.8.0-dev.1) (2026-11-29)

### ✨ New Features

* **monitorcontrol:** unlock premium features on 3.1.0 ([da9e224](https://github.com/franticg33k/morphe-patches/commit/da9e224822b7245464f538417e4b8a02a5556426))

## [1.7.3-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.7.2...v1.7.3-dev.1) (2026-11-23)

### 🐛 Bug Fixes

* **karobar:** re-anchor premium unlock on 7.9.0 ([513f41d](https://github.com/franticg33k/morphe-patches/commit/513f41d57859978280e890913ec7d31c2cc8d9b3))

## [1.7.2](https://github.com/franticg33k/morphe-patches/compare/v1.7.1...v1.7.2) (2026-11-03)

### 🐛 Bug Fixes

* **hamropatro:** drop the app, PairIP blocks every re-signed build ([417db55](https://github.com/franticg33k/morphe-patches/commit/417db55421f36fae242f4fd103fb744ac31609ca)), closes [#00](https://github.com/franticg33k/morphe-patches/issues/00)
* **hamropatro:** state that PairIP blocks every re-signed 11.1.2 build ([2977497](https://github.com/franticg33k/morphe-patches/commit/297749726eca96eea86ce2376668d844e1cc66c3)), closes [#00](https://github.com/franticg33k/morphe-patches/issues/00)

## [1.7.2-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.7.1...v1.7.2-dev.1) (2026-11-01)

### 🐛 Bug Fixes

* **hamropatro:** drop the app, PairIP blocks every re-signed build ([417db55](https://github.com/franticg33k/morphe-patches/commit/417db55421f36fae242f4fd103fb744ac31609ca)), closes [#00](https://github.com/franticg33k/morphe-patches/issues/00)
* **hamropatro:** state that PairIP blocks every re-signed 11.1.2 build ([2977497](https://github.com/franticg33k/morphe-patches/commit/297749726eca96eea86ce2376668d844e1cc66c3)), closes [#00](https://github.com/franticg33k/morphe-patches/issues/00)

## [1.7.1](https://github.com/franticg33k/morphe-patches/compare/v1.7.0...v1.7.1) (2026-11-01)

### 🐛 Bug Fixes

* **hamropatro:** block ads at the app's ad policy gate for 11.1.2 ([6f036b6](https://github.com/franticg33k/morphe-patches/commit/6f036b697edd585ec4ecc8fe42e5852f028d6827))
* **jellywatch:** re-anchor Unlock Premium on 2.0.REV-1758 ([38f78d9](https://github.com/franticg33k/morphe-patches/commit/38f78d9ef65ed9998e8b5599f947284df79b64eb))
* **jellywatchtv:** force PremiumStatus.isPremium across constructor shapes ([8468688](https://github.com/franticg33k/morphe-patches/commit/8468688d50e92f1ce875fcb09c58bef8a1f78d89))
* **nepalipatro:** re-aim libapp.so ad-block offsets for 6.11.6 ([a90baf0](https://github.com/franticg33k/morphe-patches/commit/a90baf016502b3c5be710eaa46fcaa4fb1ac0507))

## [1.7.1-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.7.0...v1.7.1-dev.1) (2026-11-01)

### 🐛 Bug Fixes

* **hamropatro:** block ads at the app's ad policy gate for 11.1.2 ([6f036b6](https://github.com/franticg33k/morphe-patches/commit/6f036b697edd585ec4ecc8fe42e5852f028d6827))
* **jellywatch:** re-anchor Unlock Premium on 2.0.REV-1758 ([38f78d9](https://github.com/franticg33k/morphe-patches/commit/38f78d9ef65ed9998e8b5599f947284df79b64eb))
* **jellywatchtv:** force PremiumStatus.isPremium across constructor shapes ([8468688](https://github.com/franticg33k/morphe-patches/commit/8468688d50e92f1ce875fcb09c58bef8a1f78d89))
* **nepalipatro:** re-aim libapp.so ad-block offsets for 6.11.6 ([a90baf0](https://github.com/franticg33k/morphe-patches/commit/a90baf016502b3c5be710eaa46fcaa4fb1ac0507))

## [1.7.0](https://github.com/franticg33k/morphe-patches/compare/v1.6.0...v1.7.0) (2026-10-31)

### 🐛 Bug Fixes

* **byair:** re-aim Remove Update Prompt at 2.42.0 with name-free fingerprints ([0cf8a60](https://github.com/franticg33k/morphe-patches/commit/0cf8a60eb5714d6356c262e135fc39fdfa341295))
* **creatorsapp:** repair broken string literal in the Wi-Fi patch description ([f77c168](https://github.com/franticg33k/morphe-patches/commit/f77c16867b3beba729c70275f92f1e5dd99154f1))
* **prismatica:** make the watermark patch version-aware and add an appdata mirror ([cb71611](https://github.com/franticg33k/morphe-patches/commit/cb71611525b37ad6a4c693caaea148ce663dea0f)), closes [#0x1ac](https://github.com/franticg33k/morphe-patches/issues/0x1ac)

### ✨ New Features

* **creatorsapp:** add ZV-E10 support and skip-mandatory-sign-in patches ([a535ef8](https://github.com/franticg33k/morphe-patches/commit/a535ef80cb271a472d0043d6bd94097e35fadb69))
* **creatorsapp:** connect the ZV-E10 by scanning the camera's Wi-Fi QR ([c13e14d](https://github.com/franticg33k/morphe-patches/commit/c13e14d087aa80841b205ebeaca481b5decfbad8))
* **marriage:** add interstitial and rewarded ad removal patches ([45ba8eb](https://github.com/franticg33k/morphe-patches/commit/45ba8eb1f1b88cdeff18f3b908df5b958bb51ad2))
* **prismatica:** unlock Pro by pinning the Dart isPro flag at its single writer ([4affd16](https://github.com/franticg33k/morphe-patches/commit/4affd168d70dc9b626d0e2c31668e1acc5eaf3ca)), closes [#0x30](https://github.com/franticg33k/morphe-patches/issues/0x30) [#0x20](https://github.com/franticg33k/morphe-patches/issues/0x20) [#0x30](https://github.com/franticg33k/morphe-patches/issues/0x30)

### 🚀 Updated App Support

* byAir 2.42.0, Atlas Photo 2.8.2, Fricam 1.7.4, Native Camera 1.4.5 ([3a5974d](https://github.com/franticg33k/morphe-patches/commit/3a5974daed7b3ec25324902c9912d196fba90f22))

## [1.7.0-dev.5](https://github.com/franticg33k/morphe-patches/compare/v1.7.0-dev.4...v1.7.0-dev.5) (2026-10-31)

### ✨ New Features

* **prismatica:** unlock Pro by pinning the Dart isPro flag at its single writer ([4affd16](https://github.com/franticg33k/morphe-patches/commit/4affd168d70dc9b626d0e2c31668e1acc5eaf3ca)), closes [#0x30](https://github.com/franticg33k/morphe-patches/issues/0x30) [#0x20](https://github.com/franticg33k/morphe-patches/issues/0x20) [#0x30](https://github.com/franticg33k/morphe-patches/issues/0x30)

## [1.7.0-dev.4](https://github.com/franticg33k/morphe-patches/compare/v1.7.0-dev.3...v1.7.0-dev.4) (2026-10-31)

### ✨ New Features

* **creatorsapp:** connect the ZV-E10 by scanning the camera's Wi-Fi QR ([c13e14d](https://github.com/franticg33k/morphe-patches/commit/c13e14d087aa80841b205ebeaca481b5decfbad8))

## [1.7.0-dev.3](https://github.com/franticg33k/morphe-patches/compare/v1.7.0-dev.2...v1.7.0-dev.3) (2026-10-31)

### 🐛 Bug Fixes

* **creatorsapp:** repair broken string literal in the Wi-Fi patch description ([f77c168](https://github.com/franticg33k/morphe-patches/commit/f77c16867b3beba729c70275f92f1e5dd99154f1))

## [1.7.0-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.7.0-dev.1...v1.7.0-dev.2) (2026-10-31)

### 🐛 Bug Fixes

* **prismatica:** make the watermark patch version-aware and add an appdata mirror ([cb71611](https://github.com/franticg33k/morphe-patches/commit/cb71611525b37ad6a4c693caaea148ce663dea0f)), closes [#0x1ac](https://github.com/franticg33k/morphe-patches/issues/0x1ac)

### ✨ New Features

* **creatorsapp:** add ZV-E10 support and skip-mandatory-sign-in patches ([a535ef8](https://github.com/franticg33k/morphe-patches/commit/a535ef80cb271a472d0043d6bd94097e35fadb69))

## [1.7.0-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.6.1-dev.2...v1.7.0-dev.1) (2026-10-30)

### ✨ New Features

* **marriage:** add interstitial and rewarded ad removal patches ([45ba8eb](https://github.com/franticg33k/morphe-patches/commit/45ba8eb1f1b88cdeff18f3b908df5b958bb51ad2))

## [1.6.1-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.6.1-dev.1...v1.6.1-dev.2) (2026-10-30)

### 🐛 Bug Fixes

* **byair:** re-aim Remove Update Prompt at 2.42.0 with name-free fingerprints ([0cf8a60](https://github.com/franticg33k/morphe-patches/commit/0cf8a60eb5714d6356c262e135fc39fdfa341295))

## [1.6.1-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.6.0...v1.6.1-dev.1) (2026-10-29)

### 🚀 Updated App Support

* byAir 2.42.0, Atlas Photo 2.8.2, Fricam 1.7.4, Native Camera 1.4.5 ([3a5974d](https://github.com/franticg33k/morphe-patches/commit/3a5974daed7b3ec25324902c9912d196fba90f22))

## [1.6.0](https://github.com/franticg33k/morphe-patches/compare/v1.5.1...v1.6.0) (2026-10-21)

### ✨ New Features

* **marriage:** skip hourly gift cooldown and pay out on ad-load failure ([7811ecb](https://github.com/franticg33k/morphe-patches/commit/7811ecb1079f0f26731adfb0ad8f1eb71c42d8cb))

## [1.6.0-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.5.1...v1.6.0-dev.1) (2026-10-20)

### ✨ New Features

* **marriage:** skip hourly gift cooldown and pay out on ad-load failure ([7811ecb](https://github.com/franticg33k/morphe-patches/commit/7811ecb1079f0f26731adfb0ad8f1eb71c42d8cb))

## [1.5.1](https://github.com/franticg33k/morphe-patches/compare/v1.5.0...v1.5.1) (2026-10-19)

### 🐛 Bug Fixes

* **atlasphoto:** locate the branching setIsProMember setter in 2.7.9 ([cd3b267](https://github.com/franticg33k/morphe-patches/commit/cd3b267c5d7a7a43e4b945c807f62012a3e5486f))
* **byair:** drop the dead UpdateSubscriptionUserId stub from Enable Online Pro ([2990578](https://github.com/franticg33k/morphe-patches/commit/2990578ef0628db348ddddfe6a1d1290f3d0495c)), closes [#51](https://github.com/franticg33k/morphe-patches/issues/51)

## [1.5.1-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.5.1-dev.1...v1.5.1-dev.2) (2026-10-19)

### 🐛 Bug Fixes

* **atlasphoto:** locate the branching setIsProMember setter in 2.7.9 ([cd3b267](https://github.com/franticg33k/morphe-patches/commit/cd3b267c5d7a7a43e4b945c807f62012a3e5486f))

## [1.5.1-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.5.0...v1.5.1-dev.1) (2026-10-19)

### 🐛 Bug Fixes

* **byair:** drop the dead UpdateSubscriptionUserId stub from Enable Online Pro ([2990578](https://github.com/franticg33k/morphe-patches/commit/2990578ef0628db348ddddfe6a1d1290f3d0495c)), closes [#51](https://github.com/franticg33k/morphe-patches/issues/51)

## [1.5.0](https://github.com/franticg33k/morphe-patches/compare/v1.4.2...v1.5.0) (2026-10-16)

### 🐛 Bug Fixes

* **nepalipatro:** close every interstitial presenter, not just the popup gate ([58f6b01](https://github.com/franticg33k/morphe-patches/commit/58f6b0191cb958789b8371990d0fc8ea32c9bf0e)), closes [#0x961d78](https://github.com/franticg33k/morphe-patches/issues/0x961d78) [#0x961d68](https://github.com/franticg33k/morphe-patches/issues/0x961d68) [#0x9617a4](https://github.com/franticg33k/morphe-patches/issues/0x9617a4) [#0x9617a4](https://github.com/franticg33k/morphe-patches/issues/0x9617a4) [#-0x10](https://github.com/franticg33k/morphe-patches/issues/-0x10)
* **tools:** never hand a sources or javadoc .mpp to the patcher or the gate ([7e99531](https://github.com/franticg33k/morphe-patches/commit/7e99531166a9810b07442a96936c5c441080cc27))

### ✨ New Features

* **nepalipatro:** drop the raster ad slots, not just the presenters ([efb504c](https://github.com/franticg33k/morphe-patches/commit/efb504cca6df7337a82c0614c81ed9d22cfa4211))
* **tools:** make the pipeline run on Linux and macOS, not just Windows ([d167160](https://github.com/franticg33k/morphe-patches/commit/d1671600909acf7c6e048aad9f71bb022e959d3a))

### 🚀 Updated App Support

* **byair:** pin the byAir patches to 2.41.0 ([b8cd5be](https://github.com/franticg33k/morphe-patches/commit/b8cd5be699188155fb3e9d9c6c91ec59cf70b62b))

## [1.5.0-dev.3](https://github.com/franticg33k/morphe-patches/compare/v1.5.0-dev.2...v1.5.0-dev.3) (2026-10-16)

### 🚀 Updated App Support

* **byair:** pin the byAir patches to 2.41.0 ([b8cd5be](https://github.com/franticg33k/morphe-patches/commit/b8cd5be699188155fb3e9d9c6c91ec59cf70b62b))

## [1.5.0-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.5.0-dev.1...v1.5.0-dev.2) (2026-10-16)

### 🐛 Bug Fixes

* **tools:** never hand a sources or javadoc .mpp to the patcher or the gate ([7e99531](https://github.com/franticg33k/morphe-patches/commit/7e99531166a9810b07442a96936c5c441080cc27))

## [1.5.0-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.4.2...v1.5.0-dev.1) (2026-10-16)

### 🐛 Bug Fixes

* **nepalipatro:** close every interstitial presenter, not just the popup gate ([58f6b01](https://github.com/franticg33k/morphe-patches/commit/58f6b0191cb958789b8371990d0fc8ea32c9bf0e)), closes [#0x961d78](https://github.com/franticg33k/morphe-patches/issues/0x961d78) [#0x961d68](https://github.com/franticg33k/morphe-patches/issues/0x961d68) [#0x9617a4](https://github.com/franticg33k/morphe-patches/issues/0x9617a4) [#0x9617a4](https://github.com/franticg33k/morphe-patches/issues/0x9617a4) [#-0x10](https://github.com/franticg33k/morphe-patches/issues/-0x10)

### ✨ New Features

* **nepalipatro:** drop the raster ad slots, not just the presenters ([efb504c](https://github.com/franticg33k/morphe-patches/commit/efb504cca6df7337a82c0614c81ed9d22cfa4211))
* **tools:** make the pipeline run on Linux and macOS, not just Windows ([d167160](https://github.com/franticg33k/morphe-patches/commit/d1671600909acf7c6e048aad9f71bb022e959d3a))

## [1.4.2](https://github.com/franticg33k/morphe-patches/compare/v1.4.1...v1.4.2) (2026-09-29)

### 🐛 Bug Fixes

* Fricam Edge - take the first Boolean.valueOf, do not assert there is one ([126dbc8](https://github.com/franticg33k/morphe-patches/commit/126dbc885a70634aac36b6a6d822eb2c83383655))
* pin Fricam to 1.6.5, and cross-check every app's AppTarget list ([ca05fea](https://github.com/franticg33k/morphe-patches/commit/ca05fea9dd5ae248e15b4b51e04395e046b72b6f))

### 🚀 Updated App Support

* re-verify Fricam 1.6.5 and JellyWatch TV 1.0.REV-0570; record JellyWatch Admin drift ([0610e0f](https://github.com/franticg33k/morphe-patches/commit/0610e0f36b7fc30125558d7bde06c54d2c707430))

## [1.4.2-dev.3](https://github.com/franticg33k/morphe-patches/compare/v1.4.2-dev.2...v1.4.2-dev.3) (2026-09-29)

### 🐛 Bug Fixes

* Fricam Edge - take the first Boolean.valueOf, do not assert there is one ([126dbc8](https://github.com/franticg33k/morphe-patches/commit/126dbc885a70634aac36b6a6d822eb2c83383655))

## [1.4.2-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.4.2-dev.1...v1.4.2-dev.2) (2026-09-29)

### 🐛 Bug Fixes

* pin Fricam to 1.6.5, and cross-check every app's AppTarget list ([ca05fea](https://github.com/franticg33k/morphe-patches/commit/ca05fea9dd5ae248e15b4b51e04395e046b72b6f))

## [1.4.2-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.4.1...v1.4.2-dev.1) (2026-09-29)

### 🚀 Updated App Support

* re-verify Fricam 1.6.5 and JellyWatch TV 1.0.REV-0570; record JellyWatch Admin drift ([0610e0f](https://github.com/franticg33k/morphe-patches/commit/0610e0f36b7fc30125558d7bde06c54d2c707430))

## [1.4.1](https://github.com/franticg33k/morphe-patches/compare/v1.4.0...v1.4.1) (2026-09-28)

### 🚀 Updated App Support

* note the Hamro Patro patch combines with Nai64's No Ads ([ba99ad9](https://github.com/franticg33k/morphe-patches/commit/ba99ad962347bfac1300d82e391d4a6ed43f04cc))
* pin Hamro Patro compatibility to 10.7.33 ([3e17533](https://github.com/franticg33k/morphe-patches/commit/3e175331dcbb532bb4e0ba4f92a43f01fab4b5bb))
* re-pin the Hamro Patro ad patch to 10.7.33 ([4fdfd53](https://github.com/franticg33k/morphe-patches/commit/4fdfd536b3babd3130663ff95c73b6669e30c1c8))

## [1.4.1-dev.3](https://github.com/franticg33k/morphe-patches/compare/v1.4.1-dev.2...v1.4.1-dev.3) (2026-09-28)

### 🚀 Updated App Support

* pin Hamro Patro compatibility to 10.7.33 ([3e17533](https://github.com/franticg33k/morphe-patches/commit/3e175331dcbb532bb4e0ba4f92a43f01fab4b5bb))

## [1.4.1-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.4.1-dev.1...v1.4.1-dev.2) (2026-09-28)

### 🚀 Updated App Support

* note the Hamro Patro patch combines with Nai64's No Ads ([ba99ad9](https://github.com/franticg33k/morphe-patches/commit/ba99ad962347bfac1300d82e391d4a6ed43f04cc))

## [1.4.1-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.4.0...v1.4.1-dev.1) (2026-09-28)

### 🚀 Updated App Support

* re-pin the Hamro Patro ad patch to 10.7.33 ([4fdfd53](https://github.com/franticg33k/morphe-patches/commit/4fdfd536b3babd3130663ff95c73b6669e30c1c8))

## [1.4.0](https://github.com/franticg33k/morphe-patches/compare/v1.3.10...v1.4.0) (2026-09-28)

### 🐛 Bug Fixes

* **ci:** pin conventional-changelog-conventionalcommits to ^9.3.1 ([605f626](https://github.com/franticg33k/morphe-patches/commit/605f626fedd0d99ec6faef4fd74e1b746e2eb250))

### ✨ New Features

* **nostalgiatv:** unlock all client-side Pro features and strip PairIP licensing ([82f6d39](https://github.com/franticg33k/morphe-patches/commit/82f6d3905dee3fa0df73df0f54e021ade5366663))

### 🚀 Updated App Support

* block Nepali Patro ad server host so the interstitial overlay never opens ([b1d2623](https://github.com/franticg33k/morphe-patches/commit/b1d2623f771cf634baf150d819c01677727ba5a5))
* build Nepali Patro guards with dexlib2 instead of inline smali ([356f069](https://github.com/franticg33k/morphe-patches/commit/356f06925459fd7bb2209c3e05d8edb34da85e7c))
* cap Nepali Patro guard scratch registers at the InlineSmaliCompiler v15 ceiling ([1deb1ee](https://github.com/franticg33k/morphe-patches/commit/1deb1eec3008f783531f328f51021e617d6fc46e))
* derive Nepali Patro guard label positions from program order ([de1bae5](https://github.com/franticg33k/morphe-patches/commit/de1bae5435a2cea998fa1a90e13f8099e50b213e))
* fix Nepali Patro AdMob fingerprint - escape \$ in MethodChannel descriptor ([456d3da](https://github.com/franticg33k/morphe-patches/commit/456d3da54e9e98d0754549debaf91428f8897426))
* fix Nepali Patro descriptor parser emitting a stray ';' parameter ([05abecf](https://github.com/franticg33k/morphe-patches/commit/05abecfb2bd56e68c0f927e70ec01dbb95450e71))
* fix Nepali Patro guard - InlineSmaliCompiler only accepts .locals registers ([a36bba9](https://github.com/franticg33k/morphe-patches/commit/a36bba9099e3db0eca70898ab292d2d505898b98))
* fix Nepali Patro launch crash - address inserted smali with vN registers only ([1a83481](https://github.com/franticg33k/morphe-patches/commit/1a83481155e8abd8e247b3da801fff2a197fdf73))
* gate Nepali Patro interstitials in the shared callee, not a caller ([32b5b60](https://github.com/franticg33k/morphe-patches/commit/32b5b60d8e23de62377621b5feba4bf72dd8918b)), closes [#0x961d78](https://github.com/franticg33k/morphe-patches/issues/0x961d78) [#0x30](https://github.com/franticg33k/morphe-patches/issues/0x30)
* never open the Nepali Patro interstitial, not just its ad host ([405c082](https://github.com/franticg33k/morphe-patches/commit/405c0829ca9da7235002f7c1d01edcc6771fcacc)), closes [#0xc531e8](https://github.com/franticg33k/morphe-patches/issues/0xc531e8) [#-0x10](https://github.com/franticg33k/morphe-patches/issues/-0x10)
* read AdMob MethodCall from v1 - 22c/21c registers are 4-bit nibbles ([227d32b](https://github.com/franticg33k/morphe-patches/commit/227d32b701044d51392e914a2b3c009abe2a5d19))
* rework Nepali Patro Remove Ads for 6.11.5 (AdMob + flutter_adserver) ([9ecbf49](https://github.com/franticg33k/morphe-patches/commit/9ecbf49f76036081116a8d160d17a8ee93ea9838))

## [1.4.0-dev.12](https://github.com/franticg33k/morphe-patches/compare/v1.4.0-dev.11...v1.4.0-dev.12) (2026-09-28)

### 🚀 Updated App Support

* gate Nepali Patro interstitials in the shared callee, not a caller ([32b5b60](https://github.com/franticg33k/morphe-patches/commit/32b5b60d8e23de62377621b5feba4bf72dd8918b)), closes [#0x961d78](https://github.com/franticg33k/morphe-patches/issues/0x961d78) [#0x30](https://github.com/franticg33k/morphe-patches/issues/0x30)

## [1.4.0-dev.11](https://github.com/franticg33k/morphe-patches/compare/v1.4.0-dev.10...v1.4.0-dev.11) (2026-09-28)

### 🚀 Updated App Support

* never open the Nepali Patro interstitial, not just its ad host ([405c082](https://github.com/franticg33k/morphe-patches/commit/405c0829ca9da7235002f7c1d01edcc6771fcacc)), closes [#0xc531e8](https://github.com/franticg33k/morphe-patches/issues/0xc531e8) [#-0x10](https://github.com/franticg33k/morphe-patches/issues/-0x10)

## [1.4.0-dev.10](https://github.com/franticg33k/morphe-patches/compare/v1.4.0-dev.9...v1.4.0-dev.10) (2026-09-28)

### 🚀 Updated App Support

* block Nepali Patro ad server host so the interstitial overlay never opens ([b1d2623](https://github.com/franticg33k/morphe-patches/commit/b1d2623f771cf634baf150d819c01677727ba5a5))

## [1.4.0-dev.9](https://github.com/franticg33k/morphe-patches/compare/v1.4.0-dev.8...v1.4.0-dev.9) (2026-09-28)

### 🚀 Updated App Support

* fix Nepali Patro descriptor parser emitting a stray ';' parameter ([05abecf](https://github.com/franticg33k/morphe-patches/commit/05abecfb2bd56e68c0f927e70ec01dbb95450e71))

## [1.4.0-dev.8](https://github.com/franticg33k/morphe-patches/compare/v1.4.0-dev.7...v1.4.0-dev.8) (2026-09-28)

### 🚀 Updated App Support

* derive Nepali Patro guard label positions from program order ([de1bae5](https://github.com/franticg33k/morphe-patches/commit/de1bae5435a2cea998fa1a90e13f8099e50b213e))

## [1.4.0-dev.7](https://github.com/franticg33k/morphe-patches/compare/v1.4.0-dev.6...v1.4.0-dev.7) (2026-09-28)

### 🚀 Updated App Support

* read AdMob MethodCall from v1 - 22c/21c registers are 4-bit nibbles ([227d32b](https://github.com/franticg33k/morphe-patches/commit/227d32b701044d51392e914a2b3c009abe2a5d19))

## [1.4.0-dev.6](https://github.com/franticg33k/morphe-patches/compare/v1.4.0-dev.5...v1.4.0-dev.6) (2026-09-28)

### 🚀 Updated App Support

* build Nepali Patro guards with dexlib2 instead of inline smali ([356f069](https://github.com/franticg33k/morphe-patches/commit/356f06925459fd7bb2209c3e05d8edb34da85e7c))

## [1.4.0-dev.5](https://github.com/franticg33k/morphe-patches/compare/v1.4.0-dev.4...v1.4.0-dev.5) (2026-09-28)

### 🚀 Updated App Support

* cap Nepali Patro guard scratch registers at the InlineSmaliCompiler v15 ceiling ([1deb1ee](https://github.com/franticg33k/morphe-patches/commit/1deb1eec3008f783531f328f51021e617d6fc46e))

## [1.4.0-dev.4](https://github.com/franticg33k/morphe-patches/compare/v1.4.0-dev.3...v1.4.0-dev.4) (2026-09-28)

### 🚀 Updated App Support

* fix Nepali Patro guard - InlineSmaliCompiler only accepts .locals registers ([a36bba9](https://github.com/franticg33k/morphe-patches/commit/a36bba9099e3db0eca70898ab292d2d505898b98))

## [1.4.0-dev.3](https://github.com/franticg33k/morphe-patches/compare/v1.4.0-dev.2...v1.4.0-dev.3) (2026-09-28)

### 🚀 Updated App Support

* fix Nepali Patro launch crash - address inserted smali with vN registers only ([1a83481](https://github.com/franticg33k/morphe-patches/commit/1a83481155e8abd8e247b3da801fff2a197fdf73))

## [1.4.0-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.4.0-dev.1...v1.4.0-dev.2) (2026-09-27)

### 🚀 Updated App Support

* fix Nepali Patro AdMob fingerprint - escape \$ in MethodChannel descriptor ([456d3da](https://github.com/franticg33k/morphe-patches/commit/456d3da54e9e98d0754549debaf91428f8897426))

## [1.4.0-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.10...v1.4.0-dev.1) (2026-09-27)

### 🐛 Bug Fixes

* **ci:** pin conventional-changelog-conventionalcommits to ^9.3.1 ([605f626](https://github.com/franticg33k/morphe-patches/commit/605f626fedd0d99ec6faef4fd74e1b746e2eb250))

### ✨ New Features

* **nostalgiatv:** unlock all client-side Pro features and strip PairIP licensing ([82f6d39](https://github.com/franticg33k/morphe-patches/commit/82f6d3905dee3fa0df73df0f54e021ade5366663))

### 🚀 Updated App Support

* rework Nepali Patro Remove Ads for 6.11.5 (AdMob + flutter_adserver) ([9ecbf49](https://github.com/franticg33k/morphe-patches/commit/9ecbf49f76036081116a8d160d17a8ee93ea9838))

## [1.3.10](https://github.com/franticg33k/morphe-patches/compare/v1.3.9...v1.3.10) (2026-09-27)

### 🐛 Bug Fixes

* **byair:** build Result.Success boxes with the real y4a$c class ([4d06618](https://github.com/franticg33k/morphe-patches/commit/4d06618f3f0f63ea4354bf659c61941b71b860c6))
* **byair:** drop duplicate semicolon in generated Result.Success smali ([5866a3c](https://github.com/franticg33k/morphe-patches/commit/5866a3cd27949ef4c0d9d50284c23a6c3b574216))
* **byair:** resolve kotlin.Result.Success box from the APK at patch time ([4dc4525](https://github.com/franticg33k/morphe-patches/commit/4dc45256bf35face58ee6b5765980ec004a948fe))
* **fricam:** correct Edge boxing scan (Boolean.valueOf returns Ljava/lang/Boolean;) ([1acbdc5](https://github.com/franticg33k/morphe-patches/commit/1acbdc5a693cc6fecb55218bbd5a7d22ced53031))

### 🚀 Updated App Support

* add Fricam Edge unlock (self-hosted sidecar support) ([d33b327](https://github.com/franticg33k/morphe-patches/commit/d33b327d3e40ece1cf515c90ceb6e0b8a89dc984))
* add Native Camera 1.4.2 compatibility target ([87e8e3f](https://github.com/franticg33k/morphe-patches/commit/87e8e3f2dbe397d9771638228fa2c343a4cbbb2d))
* prefi ([fc147c8](https://github.com/franticg33k/morphe-patches/commit/fc147c8603a55dbc7f2dadab2ea46239e4ed8277))
* update Fricam patches for 1.4.0.1 (R8-resilient fingerprints) ([8870548](https://github.com/franticg33k/morphe-patches/commit/8870548d24310b824c7d3e5bef199ae7ccbc856b))

## [1.3.10-dev.7](https://github.com/franticg33k/morphe-patches/compare/v1.3.10-dev.6...v1.3.10-dev.7) (2026-09-27)

### 🐛 Bug Fixes

* **byair:** drop duplicate semicolon in generated Result.Success smali ([5866a3c](https://github.com/franticg33k/morphe-patches/commit/5866a3cd27949ef4c0d9d50284c23a6c3b574216))

## [1.3.10-dev.6](https://github.com/franticg33k/morphe-patches/compare/v1.3.10-dev.5...v1.3.10-dev.6) (2026-09-27)

### 🐛 Bug Fixes

* **byair:** resolve kotlin.Result.Success box from the APK at patch time ([4dc4525](https://github.com/franticg33k/morphe-patches/commit/4dc45256bf35face58ee6b5765980ec004a948fe))

## [1.3.10-dev.5](https://github.com/franticg33k/morphe-patches/compare/v1.3.10-dev.4...v1.3.10-dev.5) (2026-09-27)

### 🐛 Bug Fixes

* **byair:** build Result.Success boxes with the real y4a$c class ([4d06618](https://github.com/franticg33k/morphe-patches/commit/4d06618f3f0f63ea4354bf659c61941b71b860c6))

## [1.3.10-dev.4](https://github.com/franticg33k/morphe-patches/compare/v1.3.10-dev.3...v1.3.10-dev.4) (2026-09-27)

### 🚀 Updated App Support

* add Native Camera 1.4.2 compatibility target ([87e8e3f](https://github.com/franticg33k/morphe-patches/commit/87e8e3f2dbe397d9771638228fa2c343a4cbbb2d))
* prefi ([fc147c8](https://github.com/franticg33k/morphe-patches/commit/fc147c8603a55dbc7f2dadab2ea46239e4ed8277))

## [1.3.10-dev.3](https://github.com/franticg33k/morphe-patches/compare/v1.3.10-dev.2...v1.3.10-dev.3) (2026-09-05)

### 🐛 Bug Fixes

* **fricam:** correct Edge boxing scan (Boolean.valueOf returns Ljava/lang/Boolean;) ([1acbdc5](https://github.com/franticg33k/morphe-patches/commit/1acbdc5a693cc6fecb55218bbd5a7d22ced53031))

## [1.3.10-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.3.10-dev.1...v1.3.10-dev.2) (2026-09-04)

### 🚀 Updated App Support

* add Fricam Edge unlock (self-hosted sidecar support) ([d33b327](https://github.com/franticg33k/morphe-patches/commit/d33b327d3e40ece1cf515c90ceb6e0b8a89dc984))

## [1.3.10-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.9...v1.3.10-dev.1) (2026-09-04)

### 🚀 Updated App Support

* update Fricam patches for 1.4.0.1 (R8-resilient fingerprints) ([8870548](https://github.com/franticg33k/morphe-patches/commit/8870548d24310b824c7d3e5bef199ae7ccbc856b))

## [1.3.9](https://github.com/franticg33k/morphe-patches/compare/v1.3.8...v1.3.9) (2026-09-04)

### 🚀 Updated App Support

* fix Atlas Photo Pro unlock for 2.7.3 (structural fallback + idempotency check) ([53e7ba8](https://github.com/franticg33k/morphe-patches/commit/53e7ba894bf2ffa9f8b64bcf8ae49923b8582f2b))

## [1.3.9-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.8...v1.3.9-dev.1) (2026-09-04)

### 🚀 Updated App Support

* fix Atlas Photo Pro unlock for 2.7.3 (structural fallback + idempotency check) ([53e7ba8](https://github.com/franticg33k/morphe-patches/commit/53e7ba894bf2ffa9f8b64bcf8ae49923b8582f2b))

## [1.3.8](https://github.com/franticg33k/morphe-patches/compare/v1.3.7...v1.3.8) (2026-09-04)

### 🚀 Updated App Support

* add Bolpatra Nepal premium unlock + permanent free-trial patch ([09df518](https://github.com/franticg33k/morphe-patches/commit/09df518d563180cedf95b903d58e09c7cc52c187))
* add Fricam Pro premium unlock patch ([543dda1](https://github.com/franticg33k/morphe-patches/commit/543dda174a4c6f87451d886680e0488c2fee82b6))
* fix Fricam target versionCodes map type ([5ada541](https://github.com/franticg33k/morphe-patches/commit/5ada54137af673fb3a4c09960a87bee513314c2c))
* fix Native Camera premium unlock for 1.4 (generic fingerprints + PairIP license bypass) ([9b6be76](https://github.com/franticg33k/morphe-patches/commit/9b6be7601e02e691882c8e370bd38004f5f16df8))

## [1.3.8-dev.3](https://github.com/franticg33k/morphe-patches/compare/v1.3.8-dev.2...v1.3.8-dev.3) (2026-09-04)

### 🚀 Updated App Support

* fix Native Camera premium unlock for 1.4 (generic fingerprints + PairIP license bypass) ([9b6be76](https://github.com/franticg33k/morphe-patches/commit/9b6be7601e02e691882c8e370bd38004f5f16df8))

## [1.3.8-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.3.8-dev.1...v1.3.8-dev.2) (2026-09-03)

### 🚀 Updated App Support

* add Fricam Pro premium unlock patch ([543dda1](https://github.com/franticg33k/morphe-patches/commit/543dda174a4c6f87451d886680e0488c2fee82b6))
* fix Fricam target versionCodes map type ([5ada541](https://github.com/franticg33k/morphe-patches/commit/5ada54137af673fb3a4c09960a87bee513314c2c))

## [1.3.8-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.7...v1.3.8-dev.1) (2026-08-16)

### 🚀 Updated App Support

* add Bolpatra Nepal premium unlock + permanent free-trial patch ([09df518](https://github.com/franticg33k/morphe-patches/commit/09df518d563180cedf95b903d58e09c7cc52c187))

## [1.3.7](https://github.com/franticg33k/morphe-patches/compare/v1.3.6...v1.3.7) (2026-08-07)

### 🚀 Updated App Support

* add JellyWatch TV premium unlock patch ([f17d309](https://github.com/franticg33k/morphe-patches/commit/f17d309748c27f9ccc68d99cce1f23f47397cb44))
* fix JellyWatch premium unlock for 2.0.REV-1712 ([ed92817](https://github.com/franticg33k/morphe-patches/commit/ed92817c5fb13a2192919291ed0caea7a2ac2ec0))
* fix Native Camera premium unlock for 1.1.7 ([13c8db8](https://github.com/franticg33k/morphe-patches/commit/13c8db879f8526db74c33085cae4e4c88ed783fb))
* update app name in Compatibility for Karobar ([6724240](https://github.com/franticg33k/morphe-patches/commit/6724240631d6fea3a3b58f8901ff5670d2c1c4e2))
* update offsets and descriptions in EnablePremiumPatch for premium features ([456db10](https://github.com/franticg33k/morphe-patches/commit/456db10338e8e0bc96de2e204b3d04fd3dedfb3c))

## [1.3.7-dev.4](https://github.com/franticg33k/morphe-patches/compare/v1.3.7-dev.3...v1.3.7-dev.4) (2026-08-06)

### 🚀 Updated App Support

* fix JellyWatch premium unlock for 2.0.REV-1712 ([ed92817](https://github.com/franticg33k/morphe-patches/commit/ed92817c5fb13a2192919291ed0caea7a2ac2ec0))

## [1.3.7-dev.3](https://github.com/franticg33k/morphe-patches/compare/v1.3.7-dev.2...v1.3.7-dev.3) (2026-08-06)

### 🚀 Updated App Support

* add JellyWatch TV premium unlock patch ([f17d309](https://github.com/franticg33k/morphe-patches/commit/f17d309748c27f9ccc68d99cce1f23f47397cb44))
* fix Native Camera premium unlock for 1.1.7 ([13c8db8](https://github.com/franticg33k/morphe-patches/commit/13c8db879f8526db74c33085cae4e4c88ed783fb))

## [1.3.7-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.3.7-dev.1...v1.3.7-dev.2) (2026-08-04)

### 🚀 Updated App Support

* update app name in Compatibility for Karobar ([6724240](https://github.com/franticg33k/morphe-patches/commit/6724240631d6fea3a3b58f8901ff5670d2c1c4e2))

## [1.3.7-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.6...v1.3.7-dev.1) (2026-08-04)

### 🚀 Updated App Support

* update offsets and descriptions in EnablePremiumPatch for premium features ([456db10](https://github.com/franticg33k/morphe-patches/commit/456db10338e8e0bc96de2e204b3d04fd3dedfb3c))

## [1.3.6](https://github.com/franticg33k/morphe-patches/compare/v1.3.5...v1.3.6) (2026-07-31)

### 🚀 Updated App Support

* add native camera premium unlock patch ([be0bb33](https://github.com/franticg33k/morphe-patches/commit/be0bb33179ebe406ae17de69d7682dbb9c4172e9))
* remove oldroll patches ([97410f9](https://github.com/franticg33k/morphe-patches/commit/97410f96a8e2756fbfa8ea3e38496347a17aaca8))

## [1.3.6-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.3.6-dev.1...v1.3.6-dev.2) (2026-07-31)

### 🚀 Updated App Support

* add native camera premium unlock patch ([be0bb33](https://github.com/franticg33k/morphe-patches/commit/be0bb33179ebe406ae17de69d7682dbb9c4172e9))

## [1.3.6-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.5...v1.3.6-dev.1) (2026-07-28)

### 🚀 Updated App Support

* remove oldroll patches ([97410f9](https://github.com/franticg33k/morphe-patches/commit/97410f96a8e2756fbfa8ea3e38496347a17aaca8))

## [1.3.5](https://github.com/franticg33k/morphe-patches/compare/v1.3.4...v1.3.5) (2026-07-28)

### 🚀 Updated App Support

* remove overly broad getBoolean patch causing crashes ([df410c6](https://github.com/franticg33k/morphe-patches/commit/df410c6f3a5a168e07aef65161a9c6726a35f6d4))

## [1.3.5-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.4...v1.3.5-dev.1) (2026-07-28)

### 🚀 Updated App Support

* remove overly broad getBoolean patch causing crashes ([df410c6](https://github.com/franticg33k/morphe-patches/commit/df410c6f3a5a168e07aef65161a9c6726a35f6d4))

## [1.3.4](https://github.com/franticg33k/morphe-patches/compare/v1.3.3...v1.3.4) (2026-07-28)

### 🚀 Updated App Support

* fix fingerprints to use smali class paths ([3888e3f](https://github.com/franticg33k/morphe-patches/commit/3888e3f11105c5a67aeb1c5229724284353cfee5))

## [1.3.4-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.3...v1.3.4-dev.1) (2026-07-28)

### 🚀 Updated App Support

* fix fingerprints to use smali class paths ([3888e3f](https://github.com/franticg33k/morphe-patches/commit/3888e3f11105c5a67aeb1c5229724284353cfee5))

## [1.3.3](https://github.com/franticg33k/morphe-patches/compare/v1.3.2...v1.3.3) (2026-07-28)

### 🚀 Updated App Support

* fix oldroll package name to com.accordion.analogcam ([b201d70](https://github.com/franticg33k/morphe-patches/commit/b201d7075d0ca492231f5b60a655e5667d9e7f22))

## [1.3.3-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.2...v1.3.3-dev.1) (2026-07-28)

### 🚀 Updated App Support

* fix oldroll package name to com.accordion.analogcam ([b201d70](https://github.com/franticg33k/morphe-patches/commit/b201d7075d0ca492231f5b60a655e5667d9e7f22))

## [1.3.2](https://github.com/franticg33k/morphe-patches/compare/v1.3.1...v1.3.2) (2026-07-28)

### 🚀 Updated App Support

* add oldroll pro unlock patches ([37aa696](https://github.com/franticg33k/morphe-patches/commit/37aa696c2982594350bdfa307987743df8e02374))

## [1.3.2-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.1...v1.3.2-dev.1) (2026-07-28)

### 🚀 Updated App Support

* add oldroll pro unlock patches ([37aa696](https://github.com/franticg33k/morphe-patches/commit/37aa696c2982594350bdfa307987743df8e02374))

## [1.3.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.0...v1.3.1) (2026-07-24)

### 🚀 Updated App Support

* update JellyWatch premium patch for v2.0.REV-1710 obfuscation changes ([79b2045](https://github.com/franticg33k/morphe-patches/commit/79b2045822c93e3d0854569f08eb2b234de379d9))

## [1.3.1-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.3.0...v1.3.1-dev.1) (2026-07-24)

### 🚀 Updated App Support

* update JellyWatch premium patch for v2.0.REV-1710 obfuscation changes ([79b2045](https://github.com/franticg33k/morphe-patches/commit/79b2045822c93e3d0854569f08eb2b234de379d9))

## [1.3.0](https://github.com/franticg33k/morphe-patches/compare/v1.2.2...v1.3.0) (2026-07-14)

### ✨ New Features

* add Hamro Patro Remove Ads patch ([a907709](https://github.com/franticg33k/morphe-patches/commit/a90770932a1840b4206d605696b86f8270e9e493))

## [1.3.0-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.2.2-dev.1...v1.3.0-dev.1) (2026-07-14)

### ✨ New Features

* add Hamro Patro Remove Ads patch ([a907709](https://github.com/franticg33k/morphe-patches/commit/a90770932a1840b4206d605696b86f8270e9e493))

## [1.2.2](https://github.com/franticg33k/morphe-patches/compare/v1.2.1...v1.2.2) (2026-07-13)

### 🚀 Updated App Support

* add Atlas Photo support (Unlock Pro + Remove License Check) ([914cf24](https://github.com/franticg33k/morphe-patches/commit/914cf2447c7ea03c9f0303a63c31c9847ace5696))

## [1.2.2-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.2.1...v1.2.2-dev.1) (2026-07-13)

### 🚀 Updated App Support

* add Atlas Photo support (Unlock Pro + Remove License Check) ([914cf24](https://github.com/franticg33k/morphe-patches/commit/914cf2447c7ea03c9f0303a63c31c9847ace5696))

## [1.2.1](https://github.com/franticg33k/morphe-patches/compare/v1.2.0...v1.2.1) (2026-07-11)

### 🚀 Updated App Support

* add Provide Lite v1.4.6 support (Unlock Premium + Remove Ads) ([05824b5](https://github.com/franticg33k/morphe-patches/commit/05824b5bf11c646d4220b6992cf157aee2a0eaa3))

## [1.2.1-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.2.0...v1.2.1-dev.1) (2026-07-11)

### 🚀 Updated App Support

* add Provide Lite v1.4.6 support (Unlock Premium + Remove Ads) ([05824b5](https://github.com/franticg33k/morphe-patches/commit/05824b5bf11c646d4220b6992cf157aee2a0eaa3))

## [1.2.0](https://github.com/franticg33k/morphe-patches/compare/v1.1.2...v1.2.0) (2026-07-10)

### ✨ New Features

* add Provide Lite premium and license patches ([dd5d8d1](https://github.com/franticg33k/morphe-patches/commit/dd5d8d128195659fee962bb0e0ed6b8b8ca3cbc2))

### 🚀 Updated App Support

* add Provide Lite v1.4.0 app support ([c287260](https://github.com/franticg33k/morphe-patches/commit/c287260d5318ec0507c6c2bca9d028b450e64cc9))

## [1.2.0-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.2.0-dev.1...v1.2.0-dev.2) (2026-07-10)

### 🚀 Updated App Support

* add Provide Lite v1.4.0 app support ([c287260](https://github.com/franticg33k/morphe-patches/commit/c287260d5318ec0507c6c2bca9d028b450e64cc9))

## [1.2.0-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.1.2...v1.2.0-dev.1) (2026-07-10)

### ✨ New Features

* add Provide Lite premium and license patches ([dd5d8d1](https://github.com/franticg33k/morphe-patches/commit/dd5d8d128195659fee962bb0e0ed6b8b8ca3cbc2))

## [1.1.2](https://github.com/franticg33k/morphe-patches/compare/v1.1.1...v1.1.2) (2026-07-09)

### 🐛 Bug Fixes

* remove MoneyMitra Unlock Premium patch entirely ([c87dcb0](https://github.com/franticg33k/morphe-patches/commit/c87dcb00a936cffaa8240a828d035ec4061be734))

## [1.1.1](https://github.com/franticg33k/morphe-patches/compare/v1.1.0...v1.1.1) (2026-07-09)

## [1.1.0](https://github.com/franticg33k/morphe-patches/compare/v1.0.1...v1.1.0) (2026-07-09)

### 🐛 Bug Fixes

* remove DateActive.isActive() patch, add SubscriptionInfo.isActive() instead ([4901538](https://github.com/franticg33k/morphe-patches/commit/490153879576d7b187dff0d9febee75d13a922d4))

### ✨ New Features

* add CustomerInfo activeSubscriptions/allPurchasedProductIds patches ([de8ccd3](https://github.com/franticg33k/morphe-patches/commit/de8ccd3bd6bb85903e4092e0e4779abd3763ab49))
* add ForceActiveSubscription binary patch for MoneyMitra libapp.so ([43c2b42](https://github.com/franticg33k/morphe-patches/commit/43c2b4223201849063fc0efac9f39b27469f4dc4))
* add MoneyMitra Unlock Premium patch ([3a92eb7](https://github.com/franticg33k/morphe-patches/commit/3a92eb7ff75f338eab62d836e8462f5d96a43032))

## [1.1.0-dev.4](https://github.com/franticg33k/morphe-patches/compare/v1.1.0-dev.3...v1.1.0-dev.4) (2026-07-09)

### ✨ New Features

* add ForceActiveSubscription binary patch for MoneyMitra libapp.so ([43c2b42](https://github.com/franticg33k/morphe-patches/commit/43c2b4223201849063fc0efac9f39b27469f4dc4))

## [1.1.0-dev.3](https://github.com/franticg33k/morphe-patches/compare/v1.1.0-dev.2...v1.1.0-dev.3) (2026-07-08)

### ✨ New Features

* add CustomerInfo activeSubscriptions/allPurchasedProductIds patches ([de8ccd3](https://github.com/franticg33k/morphe-patches/commit/de8ccd3bd6bb85903e4092e0e4779abd3763ab49))

## [1.1.0-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.1.0-dev.1...v1.1.0-dev.2) (2026-07-08)

### 🐛 Bug Fixes

* remove DateActive.isActive() patch, add SubscriptionInfo.isActive() instead ([4901538](https://github.com/franticg33k/morphe-patches/commit/490153879576d7b187dff0d9febee75d13a922d4))

## [1.1.0-dev.1](https://github.com/franticg33k/morphe-patches/compare/v1.0.1...v1.1.0-dev.1) (2026-07-08)

### ✨ New Features

* add MoneyMitra Unlock Premium patch ([3a92eb7](https://github.com/franticg33k/morphe-patches/commit/3a92eb7ff75f338eab62d836e8462f5d96a43032))

## [1.0.1](https://github.com/franticg33k/morphe-patches/compare/v1.0.0...v1.0.1) (2026-07-06)

### 🚀 Updated App Support

* release v1.0.0 ([52c08f1](https://github.com/franticg33k/morphe-patches/commit/52c08f1dbf90e6f3d19ea92983b5c442d1ff13d2))

## [1.0.0-dev.2](https://github.com/franticg33k/morphe-patches/compare/v1.0.0-dev.1...v1.0.0-dev.2) (2026-07-06)

### 🚀 Updated App Support

* release v1.0.0 ([52c08f1](https://github.com/franticg33k/morphe-patches/commit/52c08f1dbf90e6f3d19ea92983b5c442d1ff13d2))

## 1.0.0-dev.1 (2026-07-06)

### 🐛 Bug Fixes

* add PATCHES_START/PATCHES_END markers to README ([ed78b27](https://github.com/franticg33k/morphe-patches/commit/ed78b27af6244a1384f1fc8472a82964793aa419))
* make gradlew executable ([0a41a85](https://github.com/franticg33k/morphe-patches/commit/0a41a8570b02f51b006d39ab5ac37930f93a2e9b))
* update repo URLs to franticg33k ([6e0abc8](https://github.com/franticg33k/morphe-patches/commit/6e0abc8b2f71b1c586200b8fddc9654073aaac80))
