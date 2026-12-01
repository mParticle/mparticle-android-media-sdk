## [Unreleased]

## [1.7.0](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.6.0...v1.7.0) (2025-12-12)


### Features

* Update Media Content Time Spent Calculations with Ad Breaks ([#74](https://github.com/mParticle/mparticle-android-media-sdk/issues/74)) ([c455557](https://github.com/mParticle/mparticle-android-media-sdk/commit/c455557357edce6335903bb9c881d38a4abf1042))


### Bug Fixes

* adjust ad break exclusion logic ([#76](https://github.com/mParticle/mparticle-android-media-sdk/issues/76)) ([84b1493](https://github.com/mParticle/mparticle-android-media-sdk/commit/84b14937fe047884db3b7c0bd1829e4784da1c48))


### Updates & Maintenance

* Migrate from OSSRH to Central Publishing Portal ([#75](https://github.com/mParticle/mparticle-android-media-sdk/issues/75)) ([ac8de37](https://github.com/mParticle/mparticle-android-media-sdk/commit/ac8de37aa1197ca5b66234c885a7a696bd3cfedb))

## [1.6.0](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.5.6...v1.6.0) (2025-06-27)


### Features

* Calculate mediaTimeSpent based on current time ([#73](https://github.com/mParticle/mparticle-android-media-sdk/issues/73)) ([5f589f0](https://github.com/mParticle/mparticle-android-media-sdk/commit/5f589f0585ab9dcb0db809ca8552d6495a9d84c1))

## [1.5.6](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.5.5...v1.5.6) (2025-06-12)


### Bug Fixes

* Correct the mapping of the mediaContentId key in the segment summary event ([#72](https://github.com/mParticle/mparticle-android-media-sdk/issues/72)) ([dad43eb](https://github.com/mParticle/mparticle-android-media-sdk/commit/dad43eb73ad36326f15e837821852a86ea3b9bd0))
* handle ad_break_id key in the ad Summary event ([#71](https://github.com/mParticle/mparticle-android-media-sdk/issues/71)) ([228a831](https://github.com/mParticle/mparticle-android-media-sdk/commit/228a83150294254c9c66fb08fb0ba8d5e27022af))

## [1.5.5](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.5.4...v1.5.5) (2025-03-28)


### Bug Fixes

* Pause mediaContentTimeSpent when logMediaContentEnd is triggered ([#70](https://github.com/mParticle/mparticle-android-media-sdk/issues/70)) ([497af13](https://github.com/mParticle/mparticle-android-media-sdk/commit/497af13ef34643589affa1e812e57cf6f695ff34))

## [1.5.4](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.5.3...v1.5.4) (2025-02-27)


### Bug Fixes

* **typo:** `StreamType.LIVE_STREAM` typo ([#65](https://github.com/mParticle/mparticle-android-media-sdk/issues/65)) ([b696dd7](https://github.com/mParticle/mparticle-android-media-sdk/commit/b696dd7989a0387aaa609257c8e5ffe5e5a0c676))

## [1.5.3](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.5.2...v1.5.3) (2025-02-18)


### Bug Fixes

* Fix mediaContentComplete calculation ([#66](https://github.com/mParticle/mparticle-android-media-sdk/issues/66)) ([#68](https://github.com/mParticle/mparticle-android-media-sdk/issues/68)) ([a7942be](https://github.com/mParticle/mparticle-android-media-sdk/commit/a7942be350cefd301152f9a2749578941ef0d68d))


### Updates & Maintenance

* 1.5.3 (release) ([74f9cd4](https://github.com/mParticle/mparticle-android-media-sdk/commit/74f9cd4970043ded50a1278b3c5fa2f7f5c99fa6)), closes [#66](https://github.com/mParticle/mparticle-android-media-sdk/issues/66) [#68](https://github.com/mParticle/mparticle-android-media-sdk/issues/68) [#53](https://github.com/mParticle/mparticle-android-media-sdk/issues/53) [#69](https://github.com/mParticle/mparticle-android-media-sdk/issues/69)
* bump org.jlleitschuh.gradle.ktlint from 11.6.0 to 11.6.1 ([#53](https://github.com/mParticle/mparticle-android-media-sdk/issues/53)) ([38e472d](https://github.com/mParticle/mparticle-android-media-sdk/commit/38e472d8a8574bc8ace5f7a85ea8437e06a5ae28))
* Update to pin conventional commits version ([#69](https://github.com/mParticle/mparticle-android-media-sdk/issues/69)) ([ead941d](https://github.com/mParticle/mparticle-android-media-sdk/commit/ead941d0d4d1c5af072e80d72b465ca83e8f5087))

## [1.5.3](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.5.2...v1.5.3) (2025-02-18)


### Bug Fixes

* Fix mediaContentComplete calculation ([#66](https://github.com/mParticle/mparticle-android-media-sdk/issues/66)) ([#68](https://github.com/mParticle/mparticle-android-media-sdk/issues/68)) ([a7942be](https://github.com/mParticle/mparticle-android-media-sdk/commit/a7942be350cefd301152f9a2749578941ef0d68d))


### Updates & Maintenance

* bump org.jlleitschuh.gradle.ktlint from 11.6.0 to 11.6.1 ([#53](https://github.com/mParticle/mparticle-android-media-sdk/issues/53)) ([38e472d](https://github.com/mParticle/mparticle-android-media-sdk/commit/38e472d8a8574bc8ace5f7a85ea8437e06a5ae28))
* Update to pin conventional commits version ([#69](https://github.com/mParticle/mparticle-android-media-sdk/issues/69)) ([ead941d](https://github.com/mParticle/mparticle-android-media-sdk/commit/ead941d0d4d1c5af072e80d72b465ca83e8f5087))

## [1.5.2](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.5.1...v1.5.2) (2023-09-21)


### Updates & Maintenance

* bump android from 1.9.0 to 1.9.10 ([#46](https://github.com/mParticle/mparticle-android-media-sdk/issues/46)) ([39d5a50](https://github.com/mParticle/mparticle-android-media-sdk/commit/39d5a50ddd1818689bed91a5b12cb56f505a12a7))
* bump org.jlleitschuh.gradle.ktlint from 11.5.0 to 11.5.1 ([#44](https://github.com/mParticle/mparticle-android-media-sdk/issues/44)) ([4d88e55](https://github.com/mParticle/mparticle-android-media-sdk/commit/4d88e55b92552d18432f2cf7a718a91faf312c6f))
* bump org.jlleitschuh.gradle.ktlint from 11.5.1 to 11.6.0 ([#49](https://github.com/mParticle/mparticle-android-media-sdk/issues/49)) ([d511ca3](https://github.com/mParticle/mparticle-android-media-sdk/commit/d511ca3e186593cbb192493b32b379fc55f8f1ca))

## [1.5.1](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.5.0...v1.5.1) (2023-08-04)


### Documentation

* Add custom media session attributes docs to readme ([#37](https://github.com/mParticle/mparticle-android-media-sdk/issues/37)) ([016f5f1](https://github.com/mParticle/mparticle-android-media-sdk/commit/016f5f1f50d01a585d7a4cccb5be02b07e0bfab2))


### Updates & Maintenance

* bump android from 1.8.10 to 1.8.22 ([#34](https://github.com/mParticle/mparticle-android-media-sdk/issues/34)) ([898b05e](https://github.com/mParticle/mparticle-android-media-sdk/commit/898b05e3332686f76c53ece60e4660dd0d6997aa))
* bump android from 1.8.22 to 1.9.0 ([#40](https://github.com/mParticle/mparticle-android-media-sdk/issues/40)) ([0495303](https://github.com/mParticle/mparticle-android-media-sdk/commit/0495303d74c034e08d9fb11ee6688614079126c5))
* bump org.jlleitschuh.gradle.ktlint from 11.3.2 to 11.4.0 ([#33](https://github.com/mParticle/mparticle-android-media-sdk/issues/33)) ([21b2497](https://github.com/mParticle/mparticle-android-media-sdk/commit/21b24973f928b91b00ba691e229d82cd6111feac))
* bump org.jlleitschuh.gradle.ktlint from 11.4.0 to 11.4.1 ([#36](https://github.com/mParticle/mparticle-android-media-sdk/issues/36)) ([3377539](https://github.com/mParticle/mparticle-android-media-sdk/commit/337753967e17011c5be316d556efb9c602718ad2))
* bump org.jlleitschuh.gradle.ktlint from 11.4.1 to 11.4.2 ([#38](https://github.com/mParticle/mparticle-android-media-sdk/issues/38)) ([1ac3f3a](https://github.com/mParticle/mparticle-android-media-sdk/commit/1ac3f3a2479a290acea030161f3ec987c72e7eac))
* bump org.jlleitschuh.gradle.ktlint from 11.4.2 to 11.5.0 ([#39](https://github.com/mParticle/mparticle-android-media-sdk/issues/39)) ([fdebf1e](https://github.com/mParticle/mparticle-android-media-sdk/commit/fdebf1e39c80a167da195572c89589caac14445f))

## [1.5.0](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.4.3...v1.5.0) (2023-05-22)


### Features

* Add Session Custom Attributes ([#25](https://github.com/mParticle/mparticle-android-media-sdk/issues/25)) ([653d8ad](https://github.com/mParticle/mparticle-android-media-sdk/commit/653d8ad57644e73d7909415307912dc17ee10166))


### Updates & Maintenance

* bump com.android.library from 7.4.1 to 7.4.2 ([#21](https://github.com/mParticle/mparticle-android-media-sdk/issues/21)) ([8316dc2](https://github.com/mParticle/mparticle-android-media-sdk/commit/8316dc2bbb10e8888a5e714b8a6aa203ef683469))
* bump org.jlleitschuh.gradle.ktlint from 11.2.0 to 11.3.1 ([#22](https://github.com/mParticle/mparticle-android-media-sdk/issues/22)) ([a91250f](https://github.com/mParticle/mparticle-android-media-sdk/commit/a91250fff8f0b96dad2f7cdcec4a4864361890a9))
* bump org.jlleitschuh.gradle.ktlint from 11.3.1 to 11.3.2 ([#27](https://github.com/mParticle/mparticle-android-media-sdk/issues/27)) ([03ae09f](https://github.com/mParticle/mparticle-android-media-sdk/commit/03ae09f167dbb3864ca17c1fcdfbfbd042045b6a))

## [1.4.3](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.4.2...v1.4.3) (2023-02-15)


### Updates & Maintenance

* add in dependabot save pr number step ([7bf4e0b](https://github.com/mParticle/mparticle-android-media-sdk/commit/7bf4e0b1be3291274e41fa1bcc763d0a05039c39))
* bump android from 1.7.20 to 1.7.21 ([#9](https://github.com/mParticle/mparticle-android-media-sdk/issues/9)) ([418791a](https://github.com/mParticle/mparticle-android-media-sdk/commit/418791aa0cd2e7c922e37ed2a21b5bbed74d5de4))
* bump android from 1.7.21 to 1.7.22 ([#10](https://github.com/mParticle/mparticle-android-media-sdk/issues/10)) ([83dda33](https://github.com/mParticle/mparticle-android-media-sdk/commit/83dda33f7e2fbfd55f703b9e6c5d25b3368a5c27))
* bump android from 1.7.22 to 1.8.0 ([#11](https://github.com/mParticle/mparticle-android-media-sdk/issues/11)) ([15717ae](https://github.com/mParticle/mparticle-android-media-sdk/commit/15717ae48e117c3b127106e6c73ca5b45eea5b60))
* bump android from 1.8.0 to 1.8.10 ([#17](https://github.com/mParticle/mparticle-android-media-sdk/issues/17)) ([5c043b4](https://github.com/mParticle/mparticle-android-media-sdk/commit/5c043b4868e2c4bc6c6c403cb97b34e60de95852))
* bump com.android.library from 7.3.1 to 7.4.0 ([#12](https://github.com/mParticle/mparticle-android-media-sdk/issues/12)) ([35ddb2f](https://github.com/mParticle/mparticle-android-media-sdk/commit/35ddb2f3d18e9dffe253121c85e07eacd704aaf2))
* bump com.android.library from 7.4.0 to 7.4.1 ([#16](https://github.com/mParticle/mparticle-android-media-sdk/issues/16)) ([23512a8](https://github.com/mParticle/mparticle-android-media-sdk/commit/23512a8e7df967c2e84f2c61a4d4ea1c07b9735b))
* bump junit from 4.12 to 4.13.2 ([#6](https://github.com/mParticle/mparticle-android-media-sdk/issues/6)) ([75e78c8](https://github.com/mParticle/mparticle-android-media-sdk/commit/75e78c86eace520d0b1ced22d210854cccbe8bb2))
* bump org.jlleitschuh.gradle.ktlint from 11.0.0 to 11.1.0 ([#14](https://github.com/mParticle/mparticle-android-media-sdk/issues/14)) ([617aba0](https://github.com/mParticle/mparticle-android-media-sdk/commit/617aba0eeb18306e8ca6f617b2f0430f1eb1af07))
* bump org.jlleitschuh.gradle.ktlint from 11.1.0 to 11.2.0 ([#18](https://github.com/mParticle/mparticle-android-media-sdk/issues/18)) ([099d0d9](https://github.com/mParticle/mparticle-android-media-sdk/commit/099d0d9237fcc2c8093b8feab2c30aa1999f179a))
* point to correct dependabot automerge version ([ef77285](https://github.com/mParticle/mparticle-android-media-sdk/commit/ef772850003a320b5072b3b9b53c674c521e9af7))

## [1.4.2](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.4.1...v1.4.2) (2022-10-24)


### Updates & Maintenance

* Add dependabot automerge job ([#7](https://github.com/mParticle/mparticle-android-media-sdk/issues/7)) ([e6a6952](https://github.com/mParticle/mparticle-android-media-sdk/commit/e6a69524fd826ccab7c11e3da3a5f70e3c4e6683))
* bump up to Android 13 and add in CI improvements ([#5](https://github.com/mParticle/mparticle-android-media-sdk/issues/5)) ([a02e72c](https://github.com/mParticle/mparticle-android-media-sdk/commit/a02e72ce887a593a4418a45db6badc88f3279ccc))

## [1.4.1](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.4.0...v1.4.1) (2022-07-07)


### Bug Fixes

* artifactId value ([#4](https://github.com/mParticle/mparticle-android-media-sdk/issues/4)) ([586c79f](https://github.com/mParticle/mparticle-android-media-sdk/commit/586c79f9a13f792c8fd7882fbea727257917adfd))

## [1.4.0](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.3.2...v1.4.0) (2022-05-26)


### Features

* add MediaSession#logError() endpoint ([#3](https://github.com/mParticle/mparticle-android-media-sdk/issues/3)) ([5bd8beb](https://github.com/mParticle/mparticle-android-media-sdk/commit/5bd8beb8fe57e532f46f698878e60092823d9a87))

### [1.3.2](https://github.com/mParticle/mparticle-android-media-sdk/compare/v1.3.1...v1.3.2) (2022-05-11)


### Updates & Maintenance

* add github workflows ([#2](https://github.com/mParticle/mparticle-android-media-sdk/issues/2)) ([5e6bbb8](https://github.com/mParticle/mparticle-android-media-sdk/commit/5e6bbb83710d0a37f32843abc1e027e7d0722334))
