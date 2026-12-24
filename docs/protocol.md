# WiiYii C1 HUD: Bluetooth LE protocol

Worked out by examining the stock WiiYii HUD Navigator app so that this app could talk to the same hardware, then confirmed on a real C1. Unofficial and incomplete.

## Transport

| Item | Value |
|---|---|
| Link | Bluetooth LE GATT, no bonding (the HUD does not appear in Android's paired devices) |
| Advertised name | `WYHUD` |
| Service | `0000fee9-0000-1000-8000-00805f9b34fb` |
| Write characteristic | `d44bc439-abfd-45a2-b575-925416129600` (write without response) |
| Read/notify characteristic | `d44bc439-abfd-45a2-b575-925416129601` |
| MTU | 80; long frames split into MTU-sized chunks, 50 ms apart |
| Power | OBD (11-18 V) or USB, so it can be tested on a desk |

## Frame

```
0x31 0x30 | CK_HI CK_LO | 0x07 | PARAM | PAYLOAD...
```

- Checksum (16 bit, big endian) = 97 + 7 + PARAM + sum(PAYLOAD).
- Raw frame is Base64 encoded, wrapped as `^<base64>$`; those ASCII bytes are written.
- The HUD reverts to the speed screen after about 1 s without a frame, so the app re-sends the current state every 1 s (keepalive).

## Messages

| PARAM | Meaning | Payload |
|---|---|---|
| 1 | Next turn | dir u16 BE, distance low 16 bits BE (m), 0x01, distance high 16 bits BE, second-turn dir u16 BE (same as dir when none). The second-icon field is NOT drawn |
| 9 | ETA | hours u8, minutes u8, remaining distance u16 BE in units of 100 m |
| 6 | Road name | length u8, then GB2312 text. Latin shows; Hebrew cannot be encoded. `01 20` (one space) clears the line |
| 3 | Speed camera | active u8, distance u16 BE; `00 00 00` cancels |
| 4 | Lane guidance | 12 bytes, one per lane, unused = 0x0F |

Samples: right turn 250 m `^MTABagcBAAMA+gEAAAAD$`; ETA 0:25, 18.3 km `^MTABQQcJABkAtw==$`.

## Lane values (PARAM 4)

`0x00` straight, `0x01` left, `0x03` right, `0x05` U-turn left, `0x08` slight right, `0x0F` no lane. Add `0x80` to mark a lane to use. The other values are not known yet.

## Direction codes: what the HUD really draws

| Code | Icon | Code | Icon |
|---|---|---|---|
| 2 | Left | 3 | Right |
| 4 | Slight left | 5 | Slight right |
| 6 | Sharp left | 7 | Sharp right |
| 8 | U-turn left | 19 | U-turn right |
| 9 | Straight | 15 | Finish |
| 11 | **Fork, right branch** (not a roundabout) | 12 | **Merge** |
| 17, 18, 20 | Straight | 21-24 | Plain left / right / straight / U-turn arrows |
| 25-28 | Plain left / right / straight / U-turn arrows | 13, 16, 14 | Parking, tunnel, toll (not re-checked) |

**The HUD has no roundabout drawings.** Codes meant for roundabouts show ordinary arrows. HUD Bridge therefore sends a plain arrow plus a text name: `ROUNDABOUT`, or `RBT EXIT n` when the exit number is known (exit 1 right, 2 straight, 3 left, else U-turn as the arrow guess).
