/**
 * Babel configuration for the example app.
 *
 * This looks redundant, because Metro falls back to the same preset without it.
 * That fallback is built once per process and keeps the first platform it was
 * asked for, so one Metro server would inline `Platform.OS` as "android" into
 * the iOS bundle (or the reverse) and iOS would fail at launch with
 * "native component 'AndroidTextInput' is not registered". With a config file
 * here, the preset reads the platform for each bundle instead.
 */
module.exports = {
    presets: ["module:@react-native/babel-preset"],
};
