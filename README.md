# Drone Operator by Mysterdogg

Not every Newsvan roaming the streets of San Andreas is just another news vehicle. Be the sensor operator of a drone, not its pilot. Use the drone to take photographs of the city and its inhabitants without anyone noticing your presence or turn a routine surveillance operation into something considerably more destructive.

## Requirements

- GTA San Andreas US 1.0
- CLEO 4.4.4

## Installation

1. Copy `DroneOperator.cs` and `DroneOperator.ini` into the game's `CLEO` folder.

## Controls (DroneOperator.ini)
| Key | Action |
|---|---|
| F (at the back of the van) | climb in / climb out |
| Mouse | aim (the aim point stays on the ground while the drone circles; `MouseSmooth` softens it) |
| Mouse wheel, Num + / - | zoom: fixed levels x1 to x32 (default) or smooth (`ZoomStyle=1`) |
| W / S | altitude up / down |
| A / D | orbit radius smaller / bigger |
| Q / E | slower / faster |
| N | vision: TV, night vision, thermal |
| Left mouse button | fire (armed mode) / take a photo (photo mode) |
| Right mouse button | armed mode / photo mode switch |
| B | return to base and rearm |
| R | aim back at the van |
| H | show / hide the controls panel (size and time in `[HUD]`) |
| F10 | reload the INI (also while operating) |

## HUD
Two modes (right mouse button, `StartMode`): **armed**, with a dotted circle around the crosshair for the laser guided missiles or the seeker brackets (the lock area) for the Stinger, and **photo**, with viewfinder corners. The NO MISSILES / NO LOCK alert is red (`AlertRed/Green/Blue`). 

Layout: crosshair, heading tape with N/E/S/W, altitude (MSL, big), drone position, heading and height over the ground (AGL); zoom and vision, speed, radius and camera angle (EL) on the left; target data (position, elevation, bearing, range) bottom right; game clock bottom centre; loadout bottom left. Color (presets in the INI: white, phosphor green, amber, cyan), phosphor glow, font, size, outline and units (metric or ft/kts) in `[HUD]`.

## Return to base
With no missiles left (and none in the air) the status line says EMPTY B RETURN TO BASE. Press B: black screen, the drone's sound goes away, `RearmTime` (2) game hours pass while DRONE RETURNING TO BASE / REARMING hh:mm shows (a real time lapse: the game's clock runs and the game runs at `RearmSpeed` %, so the world moves on), then the drone is back on its orbit with a full load of the same missile. Pressed with missiles left it only blinks MISSILES LEFT.

While you operate, the van can't be destroyed (`VanProof`, default on). With `PoliceIgnore=0` (default) you stay hidden behind the van and the police keep looking for you. While you are wanted, once a cop within `CopRadius` (40) m (or a police helicopter within `HeliRadius` (100) m) has a clear view of the van the operation ends and you climb out at the back, with "The police found the van!" in the middle of the screen (Pay 'n' Spray Reworked style, `Found*` color, size and time). With `PoliceIgnore=1` you stay hidden behind the van and everyone, police included, ignores you.

With `RefuseIfSeen=1` (default) you can't climb in while you are wanted and a cop within `SeenDistance` (40) m can see you: "The cops can see you! Lose them first.".

## Reports
On each missile hit, while the police don't know about you yet (no stars), a witness (civilian, medic or fireman) within `WitnessRadius` (50) m who can see the van calls the police with `ReportChance` (35) % chance. The call takes `ReportDelay` (10000) ms; then you get `ReportStars` (2) wanted stars (the police radio tells you). Once per operation; with no witness around nobody calls.

## Photos
In photo mode the fire key takes a photo the way the game's camera does (`CWeapon::ms_bTakePhoto`): the game's white flash, the camera's shutter sound, and the frame saved **without the HUD** as `Gallery\galleryN.jpg` in `Documents\GTA San Andreas User Files` (you see them in the game's Gallery menu). The game only saves when its own save photos option is on: `SaveToGallery=1` turns it on just for the shot and puts your setting back. The status line says PHOTO n SAVED. `Shutter`, `PhotoDelay` in `[Photo]`. 

## Weapons
Picked at random for each van (missiles per load in `[Weapons]` `HellfireAmmo` / `StingerAmmo` / `GriffinAmmo`): one of
- **2x AGM-114 Hellfire**: laser guided. The missile flies at the crosshair, so keep it on the target until impact. High power.
- **4x FIM-92 Stinger**: heat seeking, air-to-air: helicopters and planes only. Put one inside the lock area (the brackets): a box blinks around  it while locking, then turns double with LOCK. Fire once the HUD says LOCKED. Medium power.
- **6x AGM-176 Griffin**: laser guided like the Hellfire. Low power.

One missile in the air at a time, and a reload time after each shot. The status line under the loadout says READY, RELOAD n, LASE / TRACK TOF n (seconds to impact), NO LOCK / LOCKING / LOCKED, EMPTY, or PHOTO MODE. Firing with no missiles left (or a Stinger with no lock) blinks NO MISSILES / NO LOCK above the crosshair (`AlertTime`).

The missiles are the game's own rockets (`CProjectileInfo::AddProjectile`, the same as the rocket launcher and the Hydra), so they have the game's smoke trail, launch sound, collision and explosion. The script only steers them: laser guided ones turn toward the crosshair every frame (`TurnRate`); the Stinger turns (`StingerTurnRate`) toward where the locked aircraft will be (its velocity x time of flight) and blows up within `StingerFuse` m of it. Power: the Hellfire adds `HellfireBlast` (default 7, aircraft) to the rocket blast; the Stinger has the rocket blast + `StingerDamage` (750) on the aircraft; the Griffin is launched by the van as a heat seeker with no target, which gives it the game's weak rocket blast, + `GriffinDamage` (450: two hits kill a car). Speed, reload, extra blasts, damage, turn rates, fuse and lock time / area / range in `[Weapons]`.

## Memory addresses (US 1.0)
| Address | What | Use |
|---|---|---|
| `0xB7CB5C` | `CTimer::ms_fTimeStep` | frame time |
| `0xB7341B` / `0xB7341C` | `CPad::NewMouseControllerState` wheel up / down | zoom |
| `0xC402B8` | `CPostEffects::m_bNightVision` | NV mode |
| `0xC402B9` | `CPostEffects::m_bInfraredVision` | thermal mode |
| `0x70CE30` | `CSprite::CalcScreenCoors` | lock marker position on screen |
| `0x737C80` | `CProjectileInfo::AddProjectile(creator, type, x, y, z, force, dir*, victim)` cdecl | launch the game's rocket (type 19) or heat seeker (20) |
| `0xC89110` | `CProjectileInfo::ms_apProjectile[32]` | rocket object of a slot (cleared when it blows up) |
| `0xC891A8` | `gaProjectileInfo[32]` (0x24 each: +0x0C destroy time, +0x10 active) | free slot, keep alive |
| `0x52CF10` / `0xB70158` / `0xB7015C` / `0xB7CB64` | `CClock::Update` / last tick / ms per minute / time scale | rearm time lapse |
| `0xC8A7C1` | `CWeapon::ms_bTakePhoto` | take a photo (saved by `CPostEffects::Render`) |
| `0xBA6830` | `FrontEndMenuManager.m_bSavePhotos` | forced on for the shot (`SaveToGallery`) |
| `0x4D88C0` / `0x4EFE50` / `0x4EFB10` | `IsSoundBankLoaded` / `CAESound::Initialise` / `RequestNewSound` (0xB5F8B8, 0xB62CB0) | shutter sound (bank 143 slot 5 sound 45) |
| `+0x44` (physical) | `CPhysical::m_vecMoveSpeed` | missile speed and direction |
| `0xC17044` / `0xC17048` | `RsGlobal` screen width / height | screen to HUD units |
| `+0x14` (entity) | `CPlaceable::m_matrix` | sound plane tilt (engine pitch) |
| `+0x424` (vehicle) | `CAutoPilot::m_vehicleRecordingId` (int8) | sound Dodo: AI propeller sound (0x4FDFD0) |
| `0x4F6420` | `CAEVehicleAudioEntity::AddAudioEvent` (vehicle +0x138), events 0x4E/0x54 + door | door open / shut sounds |

## Changelog

- 1.0.0 *(2026-12-13)*: first public version.

