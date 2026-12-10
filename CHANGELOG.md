# Changelog

## 1.0.0

- Initial release.

### 1.0.1

- Fixed event as entrypoint detection using the entrypoint container instead of the actual listener object.

## 1.1.0

- Added support for `::<init>` for interface entrypoints. [Based off Fabric Loader 0.19.3](https://github.com/FabricMC/fabric-loader/pull/1141).

### 1.1.1

- Fixed NeoForge dependency requirement.

### 1.1.2

- Fixed NeoForge deferred register hook.

### 1.1.3

- Updated Minecraft dependency constraints.

## 1.2.0

- Updated to Minecraft 26.4.
  - Fixed crash report event injections.
  - Fixed `yumi:init` entrypoint injection.

### 1.2.1

- Fixed incompatible `yumi:init` entrypoint injection with Fabric API.

### 1.2.2

- Fixed crash on NeoForge.

## 1.3.0

- Added `yumi:client_bootstrap` entrypoint to accommodate new client registries lifecycle.
