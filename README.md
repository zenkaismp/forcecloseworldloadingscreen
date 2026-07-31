# Force Close World Loading Screen (port Forge)

Port para **Forge 1.20.2** de dois mods client-side do [kennytv](https://github.com/kennytv), reunidos num só jar:

- **Force Close Loading Screen** — fecha na hora a tela de "recebendo mundo" / carregamento de resource pack, em vez de esperar todos os chunks chegarem.
- **Keep ResourcePack on proxied server switch** — evita rebaixar e recarregar resource packs de rede com o mesmo hash ao trocar de servidor atrás de um proxy.

## Créditos e licença

Mods originais de **kennytv**, licença **MIT**. Este repositório é apenas o port para Forge; todo o crédito da ideia e do código é do autor original.

- Projeto original (Fabric): https://github.com/kennytv/kennytvs-epic-force-close-loading-screen-mod-for-fabric

## Build

```
./gradlew build
```

O jar sai em `build/libs/`.
