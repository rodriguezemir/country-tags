# CountryTags Plugin

## Minecraft Plugin for 1.21.11+.

_(in development!)_

CountryTags detecta el país de cada jugador a partir de su IP y expone esa información como un tag de chat coloreado, listo para usarse a través de PlaceholderAPI en formato texto o de cabeza de bandera.

## Cómo funciona

1. Al entrar al servidor, el plugin toma la IP del jugador y consulta una API de geolocalización configurable para obtener el `countryCode` (ISO alpha-2).
2. Ese código se resuelve contra un catálogo interno de países (`Country`), que trae para cada uno su nombre, código y un tag coloreado en formato MiniMessage (ej. `<#51B9D4>#ᴀ<#C1A427>ʀ<#51B9D4>ɢ` para Argentina). Las skins de las banderas se guardan como hash de textura en `flag-heads.properties`.
3. El jugador puede elegir o cambiar su país manualmente en cualquier momento con `/countrytag`, que abre un diálogo nativo de Minecraft con la lista completa de países.
4. El tag resultante se expone mediante PlaceholderAPI para usarlo en el chat, tablist, scoreboards, etc.

## Comandos

| Comando | Descripción |
|---|---|
| `/countrytag` | Abre un menú de diálogo para seleccionar o cambiar el país mostrado. |

## Placeholders (PlaceholderAPI)

| Placeholder | Descripción |
|---|---|
| `%countrytags_tag%` | Devuelve el tag del país (o el tag personalizado del jugador) como texto normal. |
| `%countrytags_head%` | Devuelve un carácter de uso privado que representa la cabeza de la bandera del país. El texto final debe pasarse por un renderizador que intercambie ese carácter por el componente de cabeza (ver abajo). Si el país no tiene textura en `flag-heads.properties`, devuelve una cadena vacía. |

Ambos placeholders respetan el permiso configurado: si el jugador no lo tiene, devuelven una cadena vacía.

### Cómo se representa la cabeza

Los componentes de tipo cabeza (`Component.object(...)`) no sobreviven si el texto se convierte a plano, así que `%countrytags_head%` devuelve un carácter del rango privado `U+E200..U+E4A3`, calculado como `U+E200 + 26 * (primera letra - 'A') + (segunda letra - 'A')` sobre el código ISO del país. Antes de mostrar el texto, el renderizador decodifica el carácter y lo sustituye por el componente de la cabeza de bandera. Hace falta un cliente 1.21.9 o posterior: los clientes anteriores, incluidos los conectados por ViaBackwards, no ven la bandera.

La cabeza se construye con la propiedad `textures` del perfil (Base64 del JSON con la URL `http://textures.minecraft.net/texture/<hash>`), sin paquetes de Minecraft ni resource pack.

## Configuración (`config.yml`)

```yaml
api:
  # Endpoint GET usado para resolver el país desde la IP del jugador.
  # {ip} se reemplaza por la IP del jugador.
  url: "https://free.freeipapi.com/api/json/{ip}"

permission:
  # Si está en true, el tag solo se muestra a jugadores con el permiso indicado.
  enabled: true
  node: "countrytags.tag.show"

head:
  # Si la capa exterior ("hat") de la piel de la bandera se dibuja al construir la cabeza.
  hat: true
```

## Permisos

| Permiso | Descripción | Default |
|---|---|---|
| `countrytags.tag.show` | Permite que se muestre el tag de país del jugador. | `true` |

## Requisitos

- Servidor Paper (o derivado) 1.21.11+.
- PlaceholderAPI (opcional, requerido solo para usar los placeholders).
