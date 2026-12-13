{$CLEO .cs}
Alloc($PLAYER_ACTOR, 3)
Alloc($PLAYER_CHAR, 2)

script_name 'DRONEOP'
0@ = get_label_pointer @DRONEOP_37857
4@ = get_label_pointer @DRONEOP_39905
1@ = 0
2@ = -1
gosub @DRONEOP_785

:DRONEOP_52
wait 250
if 
  is_player_playing $PLAYER_CHAR
goto_if_false @DRONEOP_52
gosub @DRONEOP_10443

:DRONEOP_80
wait 0
gosub @DRONEOP_16006
if 
  22@ == 0
goto_if_false @DRONEOP_113
wait 50

:DRONEOP_113
if 
  is_player_playing $PLAYER_CHAR
goto_if_false @DRONEOP_450
gosub @DRONEOP_10592
21@ = 0
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_450
21@ = 12
gosub @DRONEOP_584
set_lvar_int_to_lvar_int 26@ = 22@
gosub @DRONEOP_10828
if 
  22@ == 1
goto_if_false @DRONEOP_428
gosub @DRONEOP_19194
if 
  22@ == 1
goto_if_false @DRONEOP_428
21@ = 436
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_80
gosub @DRONEOP_11232
if 
  26@ == 1
goto_if_false @DRONEOP_80
gosub @DRONEOP_15557
if 
  22@ == 0
goto_if_false @DRONEOP_80
gosub @DRONEOP_11589

:DRONEOP_330
wait 0
if 
  is_player_playing $PLAYER_CHAR
goto_if_false @DRONEOP_414
if 
  does_vehicle_exist 2@
goto_if_false @DRONEOP_414
if 
  is_car_dead 2@
goto_if_false @DRONEOP_389
goto @DRONEOP_414

:DRONEOP_389
gosub @DRONEOP_13847
if 
  22@ == 1
goto_if_false @DRONEOP_330

:DRONEOP_414
gosub @DRONEOP_13090
goto @DRONEOP_80

:DRONEOP_428
22@ = 0
21@ = 436
gosub @DRONEOP_524

:DRONEOP_450
gosub @DRONEOP_11523
goto @DRONEOP_80

:DRONEOP_464
set_lvar_int_to_lvar_int 3@ = 0@
add_int_lvar_to_int_lvar 3@ += 21@
22@ = read_memory 3@ {size} 4 {vp} False
return 

:DRONEOP_494
set_lvar_int_to_lvar_int 3@ = 0@
add_int_lvar_to_int_lvar 3@ += 21@
19@ = read_memory 3@ {size} 4 {vp} False
return 

:DRONEOP_524
set_lvar_int_to_lvar_int 3@ = 0@
add_int_lvar_to_int_lvar 3@ += 21@
write_memory 3@ {size} 4 {value} 22@ {vp} False
return 

:DRONEOP_554
set_lvar_int_to_lvar_int 3@ = 0@
add_int_lvar_to_int_lvar 3@ += 21@
write_memory 3@ {size} 4 {value} 19@ {vp} False
return 

:DRONEOP_584
gosub @DRONEOP_464
24@ = 0
if 
  22@ > 0
goto_if_false @DRONEOP_639
if 
  is_key_pressed 22@
goto_if_false @DRONEOP_639
24@ = 1

:DRONEOP_639
21@ += 256
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
set_lvar_int_to_lvar_int 22@ = 24@
gosub @DRONEOP_524
21@ -= 256
22@ = 0
if and
  24@ == 1
  25@ == 0
goto_if_false @DRONEOP_724
22@ = 1

:DRONEOP_724
return 

:DRONEOP_726
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_776
if 
  is_key_pressed 22@
goto_if_false @DRONEOP_776
22@ = 1
return 

:DRONEOP_776
22@ = 0
return 

:DRONEOP_785
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "General" {key} "AZ5"
goto_if_false @DRONEOP_854
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_854
21@ = 0
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "General" {key} "ShowStatus"
goto_if_false @DRONEOP_944
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_944
21@ = 4
gosub @DRONEOP_524
22@ = 121
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "General" {key} "ReloadKey"
goto_if_false @DRONEOP_1033
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_1033
21@ = 8
gosub @DRONEOP_524
22@ = 70
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "EnterKey"
goto_if_false @DRONEOP_1117
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_1117
21@ = 12
gosub @DRONEOP_524
22@ = 1
21@ = 96
gosub @DRONEOP_524
19@ = 1.2
21@ = 196
gosub @DRONEOP_554
22@ = 100
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FrontChance"
goto_if_false @DRONEOP_1250
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_1250
21@ = 212
gosub @DRONEOP_524
22@ = 700
21@ = 216
gosub @DRONEOP_524
19@ = 60.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "StartAltitude"
goto_if_false @DRONEOP_1368
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1368
21@ = 128
gosub @DRONEOP_554
19@ = 60.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MinAltitude"
goto_if_false @DRONEOP_1461
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1461
21@ = 132
gosub @DRONEOP_554
19@ = 600.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MaxAltitude"
goto_if_false @DRONEOP_1554
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1554
21@ = 136
gosub @DRONEOP_554
19@ = 15.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "AltitudeRate"
goto_if_false @DRONEOP_1648
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1648
21@ = 164
gosub @DRONEOP_554
19@ = 150.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "StartRadius"
goto_if_false @DRONEOP_1741
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1741
21@ = 140
gosub @DRONEOP_554
19@ = 80.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MinRadius"
goto_if_false @DRONEOP_1832
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1832
21@ = 144
gosub @DRONEOP_554
19@ = 400.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MaxRadius"
goto_if_false @DRONEOP_1923
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1923
21@ = 148
gosub @DRONEOP_554
19@ = 30.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "RadiusRate"
goto_if_false @DRONEOP_2015
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2015
21@ = 168
gosub @DRONEOP_554
19@ = 27.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "StartSpeed"
goto_if_false @DRONEOP_2107
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2107
21@ = 152
gosub @DRONEOP_554
19@ = 16.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MinSpeed"
goto_if_false @DRONEOP_2197
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2197
21@ = 156
gosub @DRONEOP_554
19@ = 60.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MaxSpeed"
goto_if_false @DRONEOP_2287
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2287
21@ = 160
gosub @DRONEOP_554
19@ = 5.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "SpeedRate"
goto_if_false @DRONEOP_2378
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2378
21@ = 172
gosub @DRONEOP_554
22@ = 0
21@ = 64
gosub @DRONEOP_524
19@ = 25.0
21@ = 200
gosub @DRONEOP_554
22@ = 1
21@ = 208
gosub @DRONEOP_524
19@ = 0.0
21@ = 224
gosub @DRONEOP_554
19@ = 25.0
21@ = 248
gosub @DRONEOP_554
19@ = 60.0
21@ = 844
gosub @DRONEOP_554
19@ = 1.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "MouseSpeed"
goto_if_false @DRONEOP_2614
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2614
21@ = 176
gosub @DRONEOP_554
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "InvertY"
goto_if_false @DRONEOP_2701
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_2701
21@ = 68
gosub @DRONEOP_524
19@ = 70.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "BaseFOV"
goto_if_false @DRONEOP_2790
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2790
21@ = 180
gosub @DRONEOP_554
19@ = 1500.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "MaxRange"
goto_if_false @DRONEOP_2881
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2881
21@ = 184
gosub @DRONEOP_554
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "StartVision"
goto_if_false @DRONEOP_2972
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_2972
21@ = 104
gosub @DRONEOP_524
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "ZoomStyle"
goto_if_false @DRONEOP_3060
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3060
21@ = 108
gosub @DRONEOP_524
22@ = 250
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "ZoomCooldown"
goto_if_false @DRONEOP_3152
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3152
21@ = 112
gosub @DRONEOP_524
22@ = 80
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "ZoomStepTime"
goto_if_false @DRONEOP_3243
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3243
21@ = 244
gosub @DRONEOP_524
22@ = 83
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "AltitudeDown"
goto_if_false @DRONEOP_3333
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3333
21@ = 16
gosub @DRONEOP_524
22@ = 87
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "AltitudeUp"
goto_if_false @DRONEOP_3420
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3420
21@ = 20
gosub @DRONEOP_524
22@ = 65
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "RadiusIn"
goto_if_false @DRONEOP_3505
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3505
21@ = 24
gosub @DRONEOP_524
22@ = 68
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "RadiusOut"
goto_if_false @DRONEOP_3591
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3591
21@ = 28
gosub @DRONEOP_524
22@ = 81
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Slower"
goto_if_false @DRONEOP_3674
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3674
21@ = 32
gosub @DRONEOP_524
22@ = 69
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Faster"
goto_if_false @DRONEOP_3757
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3757
21@ = 36
gosub @DRONEOP_524
22@ = 107
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "ZoomIn"
goto_if_false @DRONEOP_3840
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3840
21@ = 40
gosub @DRONEOP_524
22@ = 109
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "ZoomOut"
goto_if_false @DRONEOP_3924
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3924
21@ = 44
gosub @DRONEOP_524
22@ = 78
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Vision"
goto_if_false @DRONEOP_4007
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4007
21@ = 48
gosub @DRONEOP_524
22@ = 82
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Recenter"
goto_if_false @DRONEOP_4092
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4092
21@ = 52
gosub @DRONEOP_524
22@ = 70
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Exit"
goto_if_false @DRONEOP_4173
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4173
21@ = 56
gosub @DRONEOP_524
22@ = 72
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Help"
goto_if_false @DRONEOP_4254
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4254
21@ = 228
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Fire"
goto_if_false @DRONEOP_4336
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4336
21@ = 252
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Units"
goto_if_false @DRONEOP_4418
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4418
21@ = 60
gosub @DRONEOP_524
22@ = 60
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Red"
goto_if_false @DRONEOP_4497
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4497
21@ = 72
gosub @DRONEOP_524
22@ = 255
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Green"
goto_if_false @DRONEOP_4579
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4579
21@ = 76
gosub @DRONEOP_524
22@ = 110
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Blue"
goto_if_false @DRONEOP_4659
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4659
21@ = 80
gosub @DRONEOP_524
22@ = 255
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Alpha"
goto_if_false @DRONEOP_4741
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4741
21@ = 84
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Font"
goto_if_false @DRONEOP_4821
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4821
21@ = 88
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Outline"
goto_if_false @DRONEOP_4904
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4904
21@ = 92
gosub @DRONEOP_524
19@ = 0.24
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "TextWidth"
goto_if_false @DRONEOP_4992
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_4992
21@ = 188
gosub @DRONEOP_554
19@ = 1.1
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "TextHeight"
goto_if_false @DRONEOP_5082
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_5082
21@ = 192
gosub @DRONEOP_554
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "ShowHelp"
goto_if_false @DRONEOP_5167
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_5167
21@ = 100
gosub @DRONEOP_524
22@ = 10000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "HelpTime"
goto_if_false @DRONEOP_5252
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_5252
21@ = 232
gosub @DRONEOP_524
19@ = 0.3
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "HelpWidth"
goto_if_false @DRONEOP_5341
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_5341
21@ = 236
gosub @DRONEOP_554
19@ = 1.3
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "HelpHeight"
goto_if_false @DRONEOP_5431
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_5431
21@ = 240
gosub @DRONEOP_554
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Glow"
goto_if_false @DRONEOP_5512
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_5512
21@ = 116
gosub @DRONEOP_524
19@ = 1.2
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "GlowSize"
goto_if_false @DRONEOP_5599
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_5599
21@ = 220
gosub @DRONEOP_554
22@ = 45
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "GlowAlpha"
goto_if_false @DRONEOP_5685
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_5685
21@ = 120
gosub @DRONEOP_524
22@ = 2
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "GlowText"
goto_if_false @DRONEOP_5769
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_5769
21@ = 124
gosub @DRONEOP_524
19@ = 120.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "HellfireSpeed"
goto_if_false @DRONEOP_5865
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_5865
21@ = 768
gosub @DRONEOP_554
19@ = 180.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerSpeed"
goto_if_false @DRONEOP_5961
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_5961
21@ = 772
gosub @DRONEOP_554
19@ = 140.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "GriffinSpeed"
goto_if_false @DRONEOP_6057
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_6057
21@ = 776
gosub @DRONEOP_554
22@ = 6000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "HellfireReload"
goto_if_false @DRONEOP_6153
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6153
21@ = 784
gosub @DRONEOP_524
22@ = 4000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerReload"
goto_if_false @DRONEOP_6248
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6248
21@ = 788
gosub @DRONEOP_524
22@ = 3000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "GriffinReload"
goto_if_false @DRONEOP_6343
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6343
21@ = 792
gosub @DRONEOP_524
22@ = 7
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "HellfireBlast"
goto_if_false @DRONEOP_6437
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6437
21@ = 800
gosub @DRONEOP_524
22@ = -1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerBlast"
goto_if_false @DRONEOP_6530
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6530
21@ = 804
gosub @DRONEOP_524
22@ = -1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "GriffinBlast"
goto_if_false @DRONEOP_6623
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6623
21@ = 808
gosub @DRONEOP_524
19@ = 4.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "TurnRate"
goto_if_false @DRONEOP_6715
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_6715
21@ = 860
gosub @DRONEOP_554
22@ = 1500
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "LockTime"
goto_if_false @DRONEOP_6805
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6805
21@ = 832
gosub @DRONEOP_524
19@ = 45.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "LockArea"
goto_if_false @DRONEOP_6897
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_6897
21@ = 836
gosub @DRONEOP_554
19@ = 800.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "LockRange"
goto_if_false @DRONEOP_6990
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_6990
21@ = 840
gosub @DRONEOP_554
22@ = 2
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Mode"
goto_if_false @DRONEOP_7072
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7072
21@ = 852
gosub @DRONEOP_524
19@ = 0.5
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "MouseSmooth"
goto_if_false @DRONEOP_7166
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_7166
21@ = 856
gosub @DRONEOP_554
22@ = 1500
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "AlertTime"
goto_if_false @DRONEOP_7253
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7253
21@ = 864
gosub @DRONEOP_524
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "StartMode"
goto_if_false @DRONEOP_7339
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7339
21@ = 868
gosub @DRONEOP_524
22@ = 255
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "AlertRed"
goto_if_false @DRONEOP_7425
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7425
21@ = 872
gosub @DRONEOP_524
22@ = 40
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "AlertGreen"
goto_if_false @DRONEOP_7512
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7512
21@ = 876
gosub @DRONEOP_524
22@ = 40
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "AlertBlue"
goto_if_false @DRONEOP_7598
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7598
21@ = 880
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "VanProof"
goto_if_false @DRONEOP_7683
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7683
21@ = 1772
gosub @DRONEOP_524
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "PoliceIgnore"
goto_if_false @DRONEOP_7772
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7772
21@ = 1780
gosub @DRONEOP_524
19@ = 40.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "CopRadius"
goto_if_false @DRONEOP_7861
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_7861
21@ = 1752
gosub @DRONEOP_554
19@ = 100.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "HeliRadius"
goto_if_false @DRONEOP_7951
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_7951
21@ = 1800
gosub @DRONEOP_554
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "RefuseIfSeen"
goto_if_false @DRONEOP_8040
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8040
21@ = 1716
gosub @DRONEOP_524
19@ = 40.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "SeenDistance"
goto_if_false @DRONEOP_8132
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_8132
21@ = 1756
gosub @DRONEOP_554
22@ = 255
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FoundRed"
goto_if_false @DRONEOP_8218
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8218
21@ = 1696
gosub @DRONEOP_524
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FoundGreen"
goto_if_false @DRONEOP_8305
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8305
21@ = 1700
gosub @DRONEOP_524
22@ = 77
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FoundBlue"
goto_if_false @DRONEOP_8391
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8391
21@ = 1704
gosub @DRONEOP_524
22@ = 60
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FoundSize"
goto_if_false @DRONEOP_8477
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8477
21@ = 1708
gosub @DRONEOP_524
22@ = 4000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FoundTime"
goto_if_false @DRONEOP_8564
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8564
21@ = 1712
gosub @DRONEOP_524
22@ = 2
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "HellfireAmmo"
goto_if_false @DRONEOP_8657
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8657
21@ = 1760
gosub @DRONEOP_524
22@ = 4
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerAmmo"
goto_if_false @DRONEOP_8749
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8749
21@ = 1764
gosub @DRONEOP_524
22@ = 6
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "GriffinAmmo"
goto_if_false @DRONEOP_8841
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8841
21@ = 1768
gosub @DRONEOP_524
22@ = 66
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Rearm"
goto_if_false @DRONEOP_8924
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8924
21@ = 1776
gosub @DRONEOP_524
22@ = 2
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "RearmTime"
goto_if_false @DRONEOP_9014
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9014
21@ = 1784
gosub @DRONEOP_524
22@ = 400
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "RearmSpeed"
goto_if_false @DRONEOP_9106
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9106
21@ = 1788
gosub @DRONEOP_524
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "HellfireDamage"
goto_if_false @DRONEOP_9201
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9201
21@ = 1728
gosub @DRONEOP_524
22@ = 750
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerDamage"
goto_if_false @DRONEOP_9296
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9296
21@ = 1732
gosub @DRONEOP_524
22@ = 450
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "GriffinDamage"
goto_if_false @DRONEOP_9391
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9391
21@ = 1736
gosub @DRONEOP_524
19@ = 10.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerTurnRate"
goto_if_false @DRONEOP_9490
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_9490
21@ = 1744
gosub @DRONEOP_554
19@ = 8.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerFuse"
goto_if_false @DRONEOP_9585
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_9585
21@ = 1748
gosub @DRONEOP_554
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Reports" {key} "Reports"
goto_if_false @DRONEOP_9673
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9673
21@ = 1720
gosub @DRONEOP_524
22@ = 35
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Reports" {key} "ReportChance"
goto_if_false @DRONEOP_9766
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9766
21@ = 1724
gosub @DRONEOP_524
19@ = 50.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Reports" {key} "WitnessRadius"
goto_if_false @DRONEOP_9863
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_9863
21@ = 1740
gosub @DRONEOP_554
22@ = 10000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Reports" {key} "ReportDelay"
goto_if_false @DRONEOP_9956
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9956
21@ = 1792
gosub @DRONEOP_524
22@ = 2
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Reports" {key} "ReportStars"
goto_if_false @DRONEOP_10048
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_10048
21@ = 1796
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Photo" {key} "SaveToGallery"
goto_if_false @DRONEOP_10140
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_10140
21@ = 884
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Photo" {key} "Shutter"
goto_if_false @DRONEOP_10226
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_10226
21@ = 888
gosub @DRONEOP_524
22@ = 800
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Photo" {key} "PhotoDelay"
goto_if_false @DRONEOP_10316
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_10316
21@ = 892
gosub @DRONEOP_524
21@ = 60
gosub @DRONEOP_464
19@ = 1.0
20@ = 3.6
if 
  22@ == 1
goto_if_false @DRONEOP_10403
19@ = 3.2808
20@ = 1.9438

:DRONEOP_10403
21@ = 448
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 20@
21@ = 452
gosub @DRONEOP_554
return 

:DRONEOP_10443
21@ = 4
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_10590
21@ = 0
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_10545
print_string_now "~y~DRONE OPERATOR 1.0.0~w~ on" {time} 2500
return 

:DRONEOP_10545
print_string_now "~y~DRONE OPERATOR 1.0.0~w~ off (AZ5=0)" {time} 2500

:DRONEOP_10590
return 

:DRONEOP_10592
21@ = 8
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_10819
gosub @DRONEOP_11523
gosub @DRONEOP_785
21@ = 4
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_10810
21@ = 0
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_10755
print_string_now "~y~DRONE OPERATOR 1.0.0~w~ reloaded: on" {time} 2500
goto @DRONEOP_10810

:DRONEOP_10755
print_string_now "~y~DRONE OPERATOR 1.0.0~w~ reloaded: off (AZ5=0)" {time} 2500

:DRONEOP_10810
22@ = 1
return 

:DRONEOP_10819
22@ = 0
return 

:DRONEOP_10828
if 
  is_char_on_foot $PLAYER_ACTOR
goto_if_false @DRONEOP_11223
27@, 28@, 29@ = get_char_coordinates $PLAYER_ACTOR
23@ = 0

:DRONEOP_10865
if 
  24@ = get_random_car_in_sphere_no_save_recursive 27@ {y} 28@ {z} 29@ {radius} 12.0 {findNext} 23@ {skipWrecked} True
goto_if_false @DRONEOP_11223
23@ = 1
25@ = get_car_model 24@
if 
  25@ == 582
goto_if_false @DRONEOP_10865
22@ = get_driver_of_car 24@
if 
  22@ == -1
goto_if_false @DRONEOP_10865
30@ = get_car_speed 24@
if 
  1.0 > 30@
goto_if_false @DRONEOP_10865
21@ = 428
gosub @DRONEOP_494
if 
  19@ == 0.0
goto_if_false @DRONEOP_11081
30@, 20@, 31@, 19@, 19@, 19@ = get_model_dimensions 25@
20@ -= 0.6
set_lvar_float_to_lvar_float 19@ = 20@
21@ = 428
gosub @DRONEOP_554

:DRONEOP_11081
set_lvar_float_to_lvar_float 20@ = 19@
30@, 31@, 19@ = get_offset_from_car_in_world_coords 24@ {xOffset} 0.0 {yOffset} 20@ {zOffset} 0.0
sub_float_lvar_from_float_lvar 19@ -= 29@
if and
  2.0 > 19@
  19@ > -2.0
goto_if_false @DRONEOP_10865
20@ = get_distance_between_coords_2d 27@ {fromY} 28@ {toX} 30@ {toZ} 31@
21@ = 196
gosub @DRONEOP_494
if 
  is_float_lvar_greater_than_float_lvar 19@ > 20@
goto_if_false @DRONEOP_10865
set_lvar_int_to_lvar_int 2@ = 24@
22@ = 1
return 

:DRONEOP_11223
22@ = 0
return 

:DRONEOP_11232
21@ = 432
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_11521
21@ = 12
gosub @DRONEOP_464
if or
  22@ < 48
  22@ > 90
goto_if_false @DRONEOP_11390
string_format 4@ {format} "Press the drone key to climb into the back and operate the ~y~drone~w~."
goto @DRONEOP_11467

:DRONEOP_11390
string_format 4@ {format} "Press ~y~%c~w~ to climb into the back and operate the ~y~drone~w~." {args} 22@ 

:DRONEOP_11467
add_text_label 'DRNHLP' {text} 4@
print_help 'DRNHLP'
set_player_enter_car_button $PLAYER_CHAR {enabled} False
22@ = 1
21@ = 432
gosub @DRONEOP_524

:DRONEOP_11521
return 

:DRONEOP_11523
21@ = 432
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_11587
clear_help 
set_player_enter_car_button $PLAYER_CHAR {enabled} True
22@ = 0
21@ = 432
gosub @DRONEOP_524

:DRONEOP_11587
return 

:DRONEOP_11589
gosub @DRONEOP_11523
gosub @DRONEOP_14487
21@ = 96
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_11654
9@ = 1
gosub @DRONEOP_19543
wait 150

:DRONEOP_11654
do_fade 400 {direction} Fade.Out
wait 450
set_char_proofs $PLAYER_ACTOR {bulletProof} True {fireProof} True {explosionProof} True {collisionProof} True {meleeProof} True
set_char_visible $PLAYER_ACTOR {state} False
freeze_char_position $PLAYER_ACTOR {state} True
set_char_collision $PLAYER_ACTOR {state} False
21@ = 1780
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_11756
set_everyone_ignore_player $PLAYER_CHAR {state} True
22@ = 1
gosub @DRONEOP_14568

:DRONEOP_11756
freeze_car_position 2@ {state} True
21@ = 1772
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_11811
set_car_proofs 2@ {bulletProof} True {fireProof} True {explosionProof} True {collisionProof} True {meleeProof} True

:DRONEOP_11811
if 
  does_vehicle_exist 2@
goto_if_false @DRONEOP_11879
control_car_door 2@ {door} CarDoor.LeftRearDoor {state} CarDoorState.Intact {angle} 0.0
control_car_door 2@ {door} CarDoor.RightRearDoor {state} CarDoorState.Intact {angle} 0.0
open_car_door_a_bit 2@ {door} CarDoor.LeftRearDoor {value} 0.0
open_car_door_a_bit 2@ {door} CarDoor.RightRearDoor {value} 0.0

:DRONEOP_11879
display_hud False
display_radar False
22@ = generate_random_int_in_range 0 {max} 2
21@ = 64
gosub @DRONEOP_524
5@, 6@, 7@ = get_car_coordinates 2@
21@ = 128
gosub @DRONEOP_494
21@ = 384
gosub @DRONEOP_554
21@ = 140
gosub @DRONEOP_494
21@ = 388
gosub @DRONEOP_554
21@ = 152
gosub @DRONEOP_494
21@ = 392
gosub @DRONEOP_554
22@ = 0
21@ = 396
gosub @DRONEOP_524
19@ = 1.0
21@ = 400
gosub @DRONEOP_554
22@ = generate_random_int_in_range 0 {max} 360
cset_lvar_float_to_lvar_int 11@ =# 22@
set_lvar_float_to_lvar_float 15@ = 5@
set_lvar_float_to_lvar_float 16@ = 6@
set_lvar_float_to_lvar_float 17@ = 7@
21@ = 416
gosub @DRONEOP_464
if 
  is_int_lvar_equal_to_int_lvar 22@ == 2@
goto_if_false @DRONEOP_12144
goto @DRONEOP_12260

:DRONEOP_12144
set_lvar_int_to_lvar_int 22@ = 2@
gosub @DRONEOP_524
22@ = generate_random_int_in_range 0 {max} 3
21@ = 408
gosub @DRONEOP_524
22@ *= 4
21@ = 1760
add_int_lvar_to_int_lvar 21@ += 22@
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_12238
goto @DRONEOP_12245

:DRONEOP_12238
22@ = 1

:DRONEOP_12245
21@ = 412
gosub @DRONEOP_524

:DRONEOP_12260
22@ = 0
21@ = 896
gosub @DRONEOP_524
21@ = 900
gosub @DRONEOP_524
21@ = 936
gosub @DRONEOP_524
22@ = -1
21@ = 928
gosub @DRONEOP_524
21@ = 924
gosub @DRONEOP_524
22@ = 0
21@ = 1284
gosub @DRONEOP_524
19@ = 0.0
21@ = 1292
gosub @DRONEOP_554
21@ = 1296
gosub @DRONEOP_554
21@ = 868
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_12451
goto @DRONEOP_12458

:DRONEOP_12451
22@ = 0

:DRONEOP_12458
21@ = 1280
gosub @DRONEOP_524
22@ = 0
21@ = 1372
gosub @DRONEOP_524
21@ = 1388
gosub @DRONEOP_524
21@ = 1392
gosub @DRONEOP_524
21@ = 1380
gosub @DRONEOP_524
21@ = 1384
gosub @DRONEOP_524
21@ = 1336
gosub @DRONEOP_524
21@ = 1332
gosub @DRONEOP_524
21@ = 1344
gosub @DRONEOP_524
21@ = 1348
gosub @DRONEOP_524
21@ = 1328
gosub @DRONEOP_524
22@ = 1
21@ = 852
21@ += 256
gosub @DRONEOP_524
21@ = 252
21@ += 256
gosub @DRONEOP_524
21@ = 1776
21@ += 256
gosub @DRONEOP_524
request_model #MISSILE
22@ = read_memory 12845752 {size} 1 {vp} False
21@ = 420
gosub @DRONEOP_524
22@ = read_memory 12845753 {size} 1 {vp} False
21@ = 424
gosub @DRONEOP_524
21@ = 104
gosub @DRONEOP_464
if and
  22@ >= 0
  2 >= 22@
goto_if_false @DRONEOP_12815
goto @DRONEOP_12822

:DRONEOP_12815
22@ = 0

:DRONEOP_12822
21@ = 404
gosub @DRONEOP_524
gosub @DRONEOP_19085
22@ = 0
21@ = 496
gosub @DRONEOP_524
22@ = 1
21@ = 460
gosub @DRONEOP_524
18@ = 0.0
gosub @DRONEOP_16694
camera_persist_fov True
21@ = 180
gosub @DRONEOP_494
camera_set_lerp_fov 19@ {to} 19@ {time} 100 {ease} True
set_fixed_camera_position 12@ {y} 13@ {z} 14@ {upVecOffsetX} 0.0 {upVecOffsetY} 0.0 {upVecOffsetZ} 0.0
point_camera_at_point 15@ {y} 16@ {z} 17@ {switchStyle} SwitchType.JumpCut
gosub @DRONEOP_20192
22@ = 1
21@ = 56
21@ += 256
gosub @DRONEOP_524
22@ = get_game_timer 
21@ = 440
gosub @DRONEOP_524
wait 100
do_fade 600 {direction} Fade.In
21@ = 100
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_13081
gosub @DRONEOP_27722

:DRONEOP_13081
1@ = 1
return 

:DRONEOP_13090
do_fade 400 {direction} Fade.Out
wait 450
gosub @DRONEOP_21204
gosub @DRONEOP_36304
gosub @DRONEOP_31830
mark_model_as_no_longer_needed #MISSILE
21@ = 420
gosub @DRONEOP_464
write_memory 12845752 {size} 1 {value} 22@ {vp} False
21@ = 424
gosub @DRONEOP_464
write_memory 12845753 {size} 1 {value} 22@ {vp} False
camera_persist_fov False
camera_reset_new_scriptables 
restore_camera_jumpcut 
display_hud True
display_radar True
26@ = 0
if 
  does_vehicle_exist 2@
goto_if_false @DRONEOP_13431
if 
  is_car_dead 2@
goto_if_false @DRONEOP_13248
goto @DRONEOP_13431

:DRONEOP_13248
26@ = 1
freeze_car_position 2@ {state} False
21@ = 1772
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_13310
set_car_proofs 2@ {bulletProof} False {fireProof} False {explosionProof} False {collisionProof} False {meleeProof} False

:DRONEOP_13310
21@ = 428
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
27@, 28@, 29@ = get_offset_from_car_in_world_coords 2@ {xOffset} 0.0 {yOffset} 20@ {zOffset} 0.0
set_char_coordinates $PLAYER_ACTOR {x} 27@ {y} 28@ {z} 29@
30@ = get_car_heading 2@
30@ += 180.0
if 
  30@ >= 360.0
goto_if_false @DRONEOP_13423
30@ -= 360.0

:DRONEOP_13423
set_char_heading $PLAYER_ACTOR {heading} 30@

:DRONEOP_13431
set_char_visible $PLAYER_ACTOR {state} True
set_char_collision $PLAYER_ACTOR {state} True
freeze_char_position $PLAYER_ACTOR {state} False
set_char_proofs $PLAYER_ACTOR {bulletProof} False {fireProof} False {explosionProof} False {collisionProof} False {meleeProof} False
21@ = 1780
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_13507
set_everyone_ignore_player $PLAYER_CHAR {state} False

:DRONEOP_13507
22@ = 0
gosub @DRONEOP_14568
set_camera_behind_player 
restore_camera_jumpcut 
if 
  26@ == 1
goto_if_false @DRONEOP_13599
21@ = 96
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_13599
open_car_door_a_bit 2@ {door} CarDoor.LeftRearDoor {value} 1.0
open_car_door_a_bit 2@ {door} CarDoor.RightRearDoor {value} 1.0

:DRONEOP_13599
wait 100
21@ = 1380
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_13715
22@ = 0
gosub @DRONEOP_524
22@ = 1
21@ = 1376
gosub @DRONEOP_524
21@ = 1712
gosub @DRONEOP_464
23@ = get_game_timer 
add_int_lvar_to_int_lvar 22@ += 23@
21@ = 1384
gosub @DRONEOP_524

:DRONEOP_13715
do_fade 500 {direction} Fade.In
8@ = get_game_timer 

:DRONEOP_13727
wait 0
gosub @DRONEOP_16006
22@ = get_game_timer 
sub_int_lvar_from_int_lvar 22@ -= 8@
if 
  600 > 22@
goto_if_false @DRONEOP_13777
goto @DRONEOP_13727

:DRONEOP_13777
if 
  26@ == 1
goto_if_false @DRONEOP_13809
9@ = 0
gosub @DRONEOP_19543

:DRONEOP_13809
gosub @DRONEOP_14527
22@ = 1
21@ = 436
gosub @DRONEOP_524
1@ = 0
return 

:DRONEOP_13847
18@ = read_memory 12045148 {size} 4 {vp} False
18@ /= 50.0
gosub @DRONEOP_10592
if 
  22@ == 1
goto_if_false @DRONEOP_13910
gosub @DRONEOP_21204
gosub @DRONEOP_20192

:DRONEOP_13910
21@ = 228
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_14004
21@ = 496
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_13990
gosub @DRONEOP_27722
goto @DRONEOP_14004

:DRONEOP_13990
22@ = 0
gosub @DRONEOP_524

:DRONEOP_14004
24@ = 16
25@ = 384
26@ = 164
10@ = 132
gosub @DRONEOP_16435
24@ = 24
25@ = 388
26@ = 168
10@ = 144
gosub @DRONEOP_16435
24@ = 32
25@ = 392
26@ = 172
10@ = 156
gosub @DRONEOP_16435
gosub @DRONEOP_16694
gosub @DRONEOP_20351
gosub @DRONEOP_17224
gosub @DRONEOP_18234
gosub @DRONEOP_24210
gosub @DRONEOP_29278
gosub @DRONEOP_29995
gosub @DRONEOP_32120
gosub @DRONEOP_33501
gosub @DRONEOP_31712
21@ = 48
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_14281
21@ = 404
gosub @DRONEOP_464
22@ += 1
if 
  22@ > 2
goto_if_false @DRONEOP_14267
22@ = 0

:DRONEOP_14267
gosub @DRONEOP_524
gosub @DRONEOP_19085

:DRONEOP_14281
set_fixed_camera_position 12@ {y} 13@ {z} 14@ {upVecOffsetX} 0.0 {upVecOffsetY} 0.0 {upVecOffsetZ} 0.0
point_camera_at_point 15@ {y} 16@ {z} 17@ {switchStyle} SwitchType.JumpCut
gosub @DRONEOP_22242
gosub @DRONEOP_15064
gosub @DRONEOP_14692
if 
  22@ == 1
goto_if_false @DRONEOP_14390
22@ = 1
21@ = 1380
gosub @DRONEOP_524
22@ = 1
return 

:DRONEOP_14390
21@ = 56
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_14478
21@ = 440
gosub @DRONEOP_464
23@ = get_game_timer 
sub_int_lvar_from_int_lvar 23@ -= 22@
if 
  23@ > 1000
goto_if_false @DRONEOP_14478
22@ = 1
return 

:DRONEOP_14478
22@ = 0
return 

:DRONEOP_14487
22@ = read_memory 12006758 {size} 1 {vp} False
22@ = 32 | 22@
write_memory 12006758 {size} 1 {value} 22@ {vp} False
return 

:DRONEOP_14527
22@ = read_memory 12006758 {size} 1 {vp} False
22@ = 223 & 22@
write_memory 12006758 {size} 1 {value} 22@ {vp} False
return 

:DRONEOP_14568
set_lvar_int_to_lvar_int 24@ = 22@
call_function_return 5694000 {numArgs} 1 {pop} 1 {args} -1 {var_funcRet} 22@ 
if 
  22@ == 0
goto_if_false @DRONEOP_14613
return 

:DRONEOP_14613
22@ += 30
23@ = read_memory 22@ {size} 1 {vp} False
if 
  24@ == 1
goto_if_false @DRONEOP_14667
23@ = 4 | 23@
goto @DRONEOP_14678

:DRONEOP_14667
23@ = 251 & 23@

:DRONEOP_14678
write_memory 22@ {size} 1 {value} 23@ {vp} False
return 

:DRONEOP_14692
21@ = 1780
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_15055
if 
  is_wanted_level_greater $PLAYER_CHAR {wantedLevel} 0
goto_if_false @DRONEOP_15055
24@ = get_game_timer 
21@ = 1372
gosub @DRONEOP_464
if 
  is_int_lvar_greater_or_equal_to_int_lvar 24@ >= 22@
goto_if_false @DRONEOP_15055
set_lvar_int_to_lvar_int 22@ = 24@
22@ += 250
gosub @DRONEOP_524
27@, 28@, 29@ = get_car_coordinates 2@
29@ += 1.0
21@ = 1752
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
21@ = 0
gosub @DRONEOP_15770
if 
  22@ == 0
goto_if_false @DRONEOP_15046
21@ = 1800
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
23@ = 0

:DRONEOP_14914
if 
  24@ = get_random_car_in_sphere_no_save_recursive 27@ {y} 28@ {z} 29@ {radius} 20@ {findNext} 23@ {skipWrecked} True
goto_if_false @DRONEOP_15055
23@ = 1
25@ = get_car_model 24@
if 
  25@ == 497
goto_if_false @DRONEOP_14914
30@, 31@, 19@ = get_car_coordinates 24@
19@ -= 1.5
if 
  is_line_of_sight_clear 30@ {fromY} 31@ {fromZ} 19@ {toX} 27@ {toY} 28@ {toZ} 29@ {buildings} True {cars} False {chars} False {objects} True {particles} False
goto_if_false @DRONEOP_14914

:DRONEOP_15046
22@ = 1
return 

:DRONEOP_15055
22@ = 0
return 

:DRONEOP_15064
21@ = 1720
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_15555
21@ = 1392
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_15261
21@ = 1396
gosub @DRONEOP_464
23@ = get_game_timer 
if 
  is_int_lvar_greater_or_equal_to_int_lvar 23@ >= 22@
goto_if_false @DRONEOP_15555
22@ = 2
21@ = 1392
gosub @DRONEOP_524
if 
  is_wanted_level_greater $PLAYER_CHAR {wantedLevel} 0
goto_if_false @DRONEOP_15211
return 

:DRONEOP_15211
21@ = 1796
gosub @DRONEOP_464
if and
  22@ >= 1
  22@ <= 6
goto_if_false @DRONEOP_15259
alter_wanted_level_no_drop $PLAYER_CHAR {wantedLevel} 22@

:DRONEOP_15259
return 

:DRONEOP_15261
if 
  22@ == 0
goto_if_false @DRONEOP_15555
21@ = 1388
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_15555
22@ = 0
gosub @DRONEOP_524
if 
  is_wanted_level_greater $PLAYER_CHAR {wantedLevel} 0
goto_if_false @DRONEOP_15368
22@ = 2
21@ = 1392
gosub @DRONEOP_524
return 

:DRONEOP_15368
21@ = 1724
gosub @DRONEOP_464
23@ = generate_random_int_in_range 0 {max} 100
if 
  is_int_lvar_greater_than_int_lvar 22@ > 23@
goto_if_false @DRONEOP_15555
27@, 28@, 29@ = get_car_coordinates 2@
29@ += 1.0
21@ = 1740
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
21@ = 1
gosub @DRONEOP_15770
if 
  22@ == 1
goto_if_false @DRONEOP_15555
22@ = 1
21@ = 1392
gosub @DRONEOP_524
21@ = 1792
gosub @DRONEOP_464
23@ = get_game_timer 
add_int_lvar_to_int_lvar 22@ += 23@
21@ = 1396
gosub @DRONEOP_524

:DRONEOP_15555
return 

:DRONEOP_15557
21@ = 1716
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_15761
if 
  is_wanted_level_greater $PLAYER_CHAR {wantedLevel} 0
goto_if_false @DRONEOP_15761
27@, 28@, 29@ = get_char_coordinates $PLAYER_ACTOR
29@ += 0.5
21@ = 1756
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
21@ = 0
gosub @DRONEOP_15770
if 
  22@ == 1
goto_if_false @DRONEOP_15761
22@ = 2
21@ = 1376
gosub @DRONEOP_524
21@ = 1712
gosub @DRONEOP_464
23@ = get_game_timer 
add_int_lvar_to_int_lvar 22@ += 23@
21@ = 1384
gosub @DRONEOP_524
22@ = 1
return 

:DRONEOP_15761
22@ = 0
return 

:DRONEOP_15770
23@ = 0

:DRONEOP_15777
if 
  24@ = get_random_char_in_sphere_no_save_recursive 27@ {y} 28@ {z} 29@ {radius} 20@ {findNext} 23@ {filter} CharSearchFilter.AnyAliveNPC
goto_if_false @DRONEOP_15997
23@ = 1
if 
  not is_char_dead 24@
goto_if_false @DRONEOP_15777
25@ = get_ped_type 24@
if 
  21@ == 1
goto_if_false @DRONEOP_15905
if or
  25@ == 4
  25@ == 5
  25@ == 18
  25@ == 19
goto_if_false @DRONEOP_15777
goto @DRONEOP_15923

:DRONEOP_15905
if 
  25@ == 6
goto_if_false @DRONEOP_15777

:DRONEOP_15923
30@, 31@, 19@ = get_char_coordinates 24@
19@ += 0.6
if 
  is_line_of_sight_clear 30@ {fromY} 31@ {fromZ} 19@ {toX} 27@ {toY} 28@ {toZ} 29@ {buildings} True {cars} False {chars} False {objects} True {particles} False
goto_if_false @DRONEOP_15777
22@ = 1
return 

:DRONEOP_15997
22@ = 0
return 

:DRONEOP_16006
21@ = 1384
gosub @DRONEOP_464
23@ = get_game_timer 
if 
  is_int_lvar_greater_than_int_lvar 22@ > 23@
goto_if_false @DRONEOP_16426
21@ = 1376
gosub @DRONEOP_464
if 
  22@ == 2
goto_if_false @DRONEOP_16133
string_format 4@ {format} "The cops can see you!~n~Lose them first."
goto @DRONEOP_16166

:DRONEOP_16133
string_format 4@ {format} "The police found the van!"

:DRONEOP_16166
add_text_label 'DRN27' {text} 4@
21@ = 1708
gosub @DRONEOP_464
cset_lvar_float_to_lvar_int 19@ =# 22@
19@ /= 100.0
27@ = 0.8
mult_float_lvar_by_float_lvar 27@ *= 19@
28@ = 1.7
mult_float_lvar_by_float_lvar 28@ *= 19@
use_text_commands True
set_text_right_justify False
set_text_justify False
set_text_wrapx 640.0
set_text_proportional True
set_text_background False
set_text_scale 27@ {heightScale} 28@
set_text_centre True
set_text_font Font.Pricedown
set_text_edge 2 {red} 0 {green} 0 {blue} 0 {alpha} 255
21@ = 1696
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 1700
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 1704
gosub @DRONEOP_464
set_text_colour 24@ {green} 25@ {blue} 22@ {alpha} 255
27@ = 320.0
28@ = 163.0
display_text 27@ {offsetTop} 28@ {key} 'DRN27'
22@ = 1
return 

:DRONEOP_16426
22@ = 0
return 

:DRONEOP_16435
set_lvar_int_to_lvar_int 21@ = 25@
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
set_lvar_int_to_lvar_int 21@ = 26@
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 28@ = 19@
mult_float_lvar_by_float_lvar 28@ *= 18@
set_lvar_int_to_lvar_int 21@ = 24@
gosub @DRONEOP_726
if 
  22@ == 1
goto_if_false @DRONEOP_16530
sub_float_lvar_from_float_lvar 27@ -= 28@

:DRONEOP_16530
set_lvar_int_to_lvar_int 21@ = 24@
21@ += 4
gosub @DRONEOP_726
if 
  22@ == 1
goto_if_false @DRONEOP_16578
add_float_lvar_to_float_lvar 27@ += 28@

:DRONEOP_16578
set_lvar_int_to_lvar_int 21@ = 10@
gosub @DRONEOP_494
if 
  is_float_lvar_greater_than_float_lvar 19@ > 27@
goto_if_false @DRONEOP_16620
set_lvar_float_to_lvar_float 27@ = 19@

:DRONEOP_16620
set_lvar_int_to_lvar_int 21@ = 10@
21@ += 4
gosub @DRONEOP_494
if 
  is_float_lvar_greater_than_float_lvar 27@ > 19@
goto_if_false @DRONEOP_16669
set_lvar_float_to_lvar_float 27@ = 19@

:DRONEOP_16669
set_lvar_float_to_lvar_float 19@ = 27@
set_lvar_int_to_lvar_int 21@ = 25@
gosub @DRONEOP_554
return 

:DRONEOP_16694
21@ = 392
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
21@ = 388
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 28@ = 19@
div_float_lvar_by_float_lvar 27@ /= 28@
mult_float_lvar_by_float_lvar 27@ *= 18@
27@ *= 57.2958
21@ = 64
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_16813
sub_float_lvar_from_float_lvar 11@ -= 27@
goto @DRONEOP_16821

:DRONEOP_16813
add_float_lvar_to_float_lvar 11@ += 27@

:DRONEOP_16821
if 
  11@ >= 360.0
goto_if_false @DRONEOP_16852
11@ -= 360.0

:DRONEOP_16852
if 
  0.0 > 11@
goto_if_false @DRONEOP_16883
11@ += 360.0

:DRONEOP_16883
29@ = cos 11@
mult_float_lvar_by_float_lvar 29@ *= 28@
set_lvar_float_to_lvar_float 12@ = 5@
add_float_lvar_to_float_lvar 12@ += 29@
29@ = sin 11@
mult_float_lvar_by_float_lvar 29@ *= 28@
set_lvar_float_to_lvar_float 13@ = 6@
add_float_lvar_to_float_lvar 13@ += 29@
21@ = 384
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 29@ = 7@
add_float_lvar_to_float_lvar 29@ += 19@
30@ = get_ground_z_for_3d_coord 12@ {y} 13@ {z} 1000.0
set_lvar_float_to_lvar_float 19@ = 30@
21@ = 456
gosub @DRONEOP_554
21@ = 200
gosub @DRONEOP_494
add_float_lvar_to_float_lvar 30@ += 19@
if 
  is_float_lvar_greater_than_float_lvar 30@ > 29@
goto_if_false @DRONEOP_17067
set_lvar_float_to_lvar_float 29@ = 30@

:DRONEOP_17067
21@ = 460
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_17124
22@ = 0
gosub @DRONEOP_524
set_lvar_float_to_lvar_float 14@ = 29@
return 

:DRONEOP_17124
31@ = 25.0
mult_float_lvar_by_float_lvar 31@ *= 18@
sub_float_lvar_from_float_lvar 29@ -= 14@
if 
  is_float_lvar_greater_than_float_lvar 29@ > 31@
goto_if_false @DRONEOP_17177
set_lvar_float_to_lvar_float 29@ = 31@

:DRONEOP_17177
31@ *= -1.0
if 
  is_float_lvar_greater_than_float_lvar 31@ > 29@
goto_if_false @DRONEOP_17214
set_lvar_float_to_lvar_float 29@ = 31@

:DRONEOP_17214
add_float_lvar_to_float_lvar 14@ += 29@
return 

:DRONEOP_17224
21@ = 52
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_17280
set_lvar_float_to_lvar_float 15@ = 5@
set_lvar_float_to_lvar_float 16@ = 6@
set_lvar_float_to_lvar_float 17@ = 7@

:DRONEOP_17280
27@, 28@ = get_pc_mouse_movement 
21@ = 68
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_17330
28@ *= -1.0

:DRONEOP_17330
21@ = 856
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 31@ = 19@
if 
  31@ > 0.9
goto_if_false @DRONEOP_17384
31@ = 0.9

:DRONEOP_17384
if 
  0.0 > 31@
goto_if_false @DRONEOP_17415
31@ = 0.0

:DRONEOP_17415
20@ = 1.0
sub_float_lvar_from_float_lvar 20@ -= 31@
mult_float_lvar_by_float_lvar 27@ *= 20@
mult_float_lvar_by_float_lvar 28@ *= 20@
21@ = 1292
gosub @DRONEOP_494
mult_float_lvar_by_float_lvar 19@ *= 31@
add_float_lvar_to_float_lvar 27@ += 19@
set_lvar_float_to_lvar_float 19@ = 27@
gosub @DRONEOP_554
21@ = 1296
gosub @DRONEOP_494
mult_float_lvar_by_float_lvar 19@ *= 31@
add_float_lvar_to_float_lvar 28@ += 19@
set_lvar_float_to_lvar_float 19@ = 28@
gosub @DRONEOP_554
21@ = 176
gosub @DRONEOP_494
20@ = get_distance_between_coords_3d 12@ {fromY} 13@ {fromZ} 14@ {toX} 15@ {toY} 16@ {toZ} 17@
mult_float_lvar_by_float_lvar 20@ *= 19@
20@ *= 0.002
21@ = 400
gosub @DRONEOP_494
div_float_lvar_by_float_lvar 20@ /= 19@
mult_float_lvar_by_float_lvar 27@ *= 20@
mult_float_lvar_by_float_lvar 28@ *= 20@
set_lvar_float_to_lvar_float 29@ = 15@
sub_float_lvar_from_float_lvar 29@ -= 12@
set_lvar_float_to_lvar_float 30@ = 16@
sub_float_lvar_from_float_lvar 30@ -= 13@
31@ = get_distance_between_coords_2d 12@ {fromY} 13@ {toX} 15@ {toZ} 16@
if 
  1.0 > 31@
goto_if_false @DRONEOP_17733
29@ = 0.0
30@ = 1.0
goto @DRONEOP_17749

:DRONEOP_17733
div_float_lvar_by_float_lvar 29@ /= 31@
div_float_lvar_by_float_lvar 30@ /= 31@

:DRONEOP_17749
set_lvar_float_to_lvar_float 19@ = 30@
mult_float_lvar_by_float_lvar 19@ *= 27@
add_float_lvar_to_float_lvar 15@ += 19@
set_lvar_float_to_lvar_float 19@ = 29@
mult_float_lvar_by_float_lvar 19@ *= 28@
add_float_lvar_to_float_lvar 15@ += 19@
set_lvar_float_to_lvar_float 19@ = 29@
mult_float_lvar_by_float_lvar 19@ *= 27@
sub_float_lvar_from_float_lvar 16@ -= 19@
set_lvar_float_to_lvar_float 19@ = 30@
mult_float_lvar_by_float_lvar 19@ *= 28@
add_float_lvar_to_float_lvar 16@ += 19@
31@ = get_distance_between_coords_2d 12@ {fromY} 13@ {toX} 15@ {toZ} 16@
21@ = 184
gosub @DRONEOP_494
if 
  is_float_lvar_greater_than_float_lvar 31@ > 19@
goto_if_false @DRONEOP_17952
div_float_lvar_by_float_lvar 19@ /= 31@
sub_float_lvar_from_float_lvar 15@ -= 12@
mult_float_lvar_by_float_lvar 15@ *= 19@
add_float_lvar_to_float_lvar 15@ += 12@
sub_float_lvar_from_float_lvar 16@ -= 13@
mult_float_lvar_by_float_lvar 16@ *= 19@
add_float_lvar_to_float_lvar 16@ += 13@

:DRONEOP_17952
30@ = get_ground_z_for_3d_coord 15@ {y} 16@ {z} 1000.0
if 
  30@ == 0.0
goto_if_false @DRONEOP_17991
return 

:DRONEOP_17991
sub_float_lvar_from_float_lvar 30@ -= 17@
set_lvar_float_to_lvar_float 31@ = 17@
sub_float_lvar_from_float_lvar 31@ -= 14@
if 
  -1.0 > 31@
goto_if_false @DRONEOP_18214
div_float_lvar_by_float_lvar 30@ /= 31@
30@ *= 0.5
if 
  30@ > 0.5
goto_if_false @DRONEOP_18085
30@ = 0.5

:DRONEOP_18085
if 
  -0.5 > 30@
goto_if_false @DRONEOP_18116
30@ = -0.5

:DRONEOP_18116
set_lvar_float_to_lvar_float 19@ = 15@
sub_float_lvar_from_float_lvar 19@ -= 12@
mult_float_lvar_by_float_lvar 19@ *= 30@
add_float_lvar_to_float_lvar 15@ += 19@
set_lvar_float_to_lvar_float 19@ = 16@
sub_float_lvar_from_float_lvar 19@ -= 13@
mult_float_lvar_by_float_lvar 19@ *= 30@
add_float_lvar_to_float_lvar 16@ += 19@
set_lvar_float_to_lvar_float 19@ = 17@
sub_float_lvar_from_float_lvar 19@ -= 14@
mult_float_lvar_by_float_lvar 19@ *= 30@
add_float_lvar_to_float_lvar 17@ += 19@
return 

:DRONEOP_18214
30@ *= 0.5
add_float_lvar_to_float_lvar 17@ += 30@
return 

:DRONEOP_18234
26@ = 0
22@ = read_memory 12006427 {size} 1 {vp} False
if 
  22@ == 0
goto_if_false @DRONEOP_18280
goto @DRONEOP_18287

:DRONEOP_18280
26@ = 1

:DRONEOP_18287
22@ = read_memory 12006428 {size} 1 {vp} False
if 
  22@ == 0
goto_if_false @DRONEOP_18326
goto @DRONEOP_18333

:DRONEOP_18326
26@ = -1

:DRONEOP_18333
21@ = 40
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_18372
26@ = 1

:DRONEOP_18372
21@ = 44
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_18411
26@ = -1

:DRONEOP_18411
if 
  26@ == 0
goto_if_false @DRONEOP_18431
return 

:DRONEOP_18431
21@ = 108
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_18470
goto @DRONEOP_18841

:DRONEOP_18470
24@ = get_game_timer 
21@ = 468
gosub @DRONEOP_464
if 
  is_int_lvar_greater_than_int_lvar 22@ > 24@
goto_if_false @DRONEOP_18511
return 

:DRONEOP_18511
21@ = 396
gosub @DRONEOP_464
add_int_lvar_to_int_lvar 22@ += 26@
if 
  0 > 22@
goto_if_false @DRONEOP_18554
return 

:DRONEOP_18554
if 
  22@ > 5
goto_if_false @DRONEOP_18574
return 

:DRONEOP_18574
gosub @DRONEOP_524
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 112
gosub @DRONEOP_464
add_int_lvar_to_int_lvar 22@ += 24@
21@ = 468
gosub @DRONEOP_524
set_lvar_int_to_lvar_int 22@ = 25@
21@ = 400
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 29@ = 19@
21@ = 180
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
div_float_lvar_by_float_lvar 27@ /= 29@
29@ = 1.0

:DRONEOP_18698
if 
  22@ > 0
goto_if_false @DRONEOP_18740
29@ *= 2.0
22@ -= 1
goto @DRONEOP_18698

:DRONEOP_18740
set_lvar_float_to_lvar_float 28@ = 19@
div_float_lvar_by_float_lvar 28@ /= 29@
set_lvar_float_to_lvar_float 19@ = 29@
21@ = 400
gosub @DRONEOP_554
21@ = 244
gosub @DRONEOP_464
if 
  22@ >= 50
goto_if_false @DRONEOP_18819
goto @DRONEOP_18826

:DRONEOP_18819
22@ = 50

:DRONEOP_18826
camera_set_lerp_fov 27@ {to} 28@ {time} 22@ {ease} False
return 

:DRONEOP_18841
21@ = 400
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 30@ = 19@
set_lvar_float_to_lvar_float 29@ = 19@
if 
  26@ == 1
goto_if_false @DRONEOP_18907
29@ *= 1.1892
goto @DRONEOP_18917

:DRONEOP_18907
29@ /= 1.1892

:DRONEOP_18917
if 
  1.0 > 29@
goto_if_false @DRONEOP_18948
29@ = 1.0

:DRONEOP_18948
if 
  29@ > 32.0
goto_if_false @DRONEOP_18979
29@ = 32.0

:DRONEOP_18979
if 
  is_float_lvar_equal_to_float_lvar 29@ == 30@
goto_if_false @DRONEOP_19000
return 

:DRONEOP_19000
21@ = 180
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
div_float_lvar_by_float_lvar 27@ /= 30@
set_lvar_float_to_lvar_float 28@ = 19@
div_float_lvar_by_float_lvar 28@ /= 29@
set_lvar_float_to_lvar_float 19@ = 29@
21@ = 400
gosub @DRONEOP_554
camera_set_lerp_fov 27@ {to} 28@ {time} 150 {ease} True
return 

:DRONEOP_19085
21@ = 404
gosub @DRONEOP_464
23@ = 0
24@ = 0
if 
  22@ == 1
goto_if_false @DRONEOP_19139
23@ = 1

:DRONEOP_19139
if 
  22@ == 2
goto_if_false @DRONEOP_19164
24@ = 1

:DRONEOP_19164
write_memory 12845752 {size} 1 {value} 23@ {vp} False
write_memory 12845753 {size} 1 {value} 24@ {vp} False
return 

:DRONEOP_19194
21@ = 212
gosub @DRONEOP_464
if 
  22@ >= 100
goto_if_false @DRONEOP_19236
22@ = 1
return 

:DRONEOP_19236
8@ = 512

:DRONEOP_19244
set_lvar_int_to_lvar_int 21@ = 8@
gosub @DRONEOP_464
if 
  is_int_lvar_equal_to_int_lvar 22@ == 2@
goto_if_false @DRONEOP_19294
21@ += 4
gosub @DRONEOP_464
return 

:DRONEOP_19294
8@ += 8
if 
  8@ >= 640
goto_if_false @DRONEOP_19244
21@ = 212
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 9@ = 22@
10@ = generate_random_int_in_range 0 {max} 100
22@ = 0
if 
  is_int_lvar_greater_than_int_lvar 9@ > 10@
goto_if_false @DRONEOP_19385
22@ = 1

:DRONEOP_19385
set_lvar_int_to_lvar_int 10@ = 22@
21@ = 476
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 8@ = 22@
if and
  8@ >= 512
  640 > 8@
goto_if_false @DRONEOP_19450
goto @DRONEOP_19458

:DRONEOP_19450
8@ = 512

:DRONEOP_19458
set_lvar_int_to_lvar_int 21@ = 8@
set_lvar_int_to_lvar_int 22@ = 2@
gosub @DRONEOP_524
21@ += 4
set_lvar_int_to_lvar_int 22@ = 10@
gosub @DRONEOP_524
8@ += 8
set_lvar_int_to_lvar_int 22@ = 8@
21@ = 476
gosub @DRONEOP_524
set_lvar_int_to_lvar_int 22@ = 10@
return 

:DRONEOP_19543
21@ = 96
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_20190
if 
  does_vehicle_exist 2@
goto_if_false @DRONEOP_20190
if 
  9@ == 1
goto_if_false @DRONEOP_19662
10@ = get_vehicle_pointer 2@
10@ += 312
22@ = 78
22@ += 4
call_method 5202976 {struct} 10@ {numArgs} 2 {pop} 0 {args} 0.0 22@ 

:DRONEOP_19662
8@ = get_game_timer 
21@ = 216
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@
if 
  23@ > 0
goto_if_false @DRONEOP_19715
goto @DRONEOP_19722

:DRONEOP_19715
23@ = 1

:DRONEOP_19722
wait 0
set_lvar_int_to_lvar_int 22@ = 23@
21@ = 1400
gosub @DRONEOP_524
gosub @DRONEOP_16006
21@ = 1400
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@
if 
  does_vehicle_exist 2@
goto_if_false @DRONEOP_20190
22@ = get_game_timer 
sub_int_lvar_from_int_lvar 22@ -= 8@
cset_lvar_float_to_lvar_int 27@ =# 22@
cset_lvar_float_to_lvar_int 28@ =# 23@
div_float_lvar_by_float_lvar 27@ /= 28@
if 
  27@ > 1.0
goto_if_false @DRONEOP_19863
27@ = 1.0

:DRONEOP_19863
if 
  9@ == 1
goto_if_false @DRONEOP_19948
28@ = 1.0
sub_float_lvar_from_float_lvar 28@ -= 27@
set_lvar_float_to_lvar_float 29@ = 28@
mult_float_lvar_by_float_lvar 29@ *= 28@
mult_float_lvar_by_float_lvar 29@ *= 28@
28@ = 1.0
sub_float_lvar_from_float_lvar 28@ -= 29@
goto @DRONEOP_19982

:DRONEOP_19948
set_lvar_float_to_lvar_float 29@ = 27@
mult_float_lvar_by_float_lvar 29@ *= 27@
28@ = 1.0
sub_float_lvar_from_float_lvar 28@ -= 29@

:DRONEOP_19982
open_car_door_a_bit 2@ {door} CarDoor.LeftRearDoor {value} 28@
open_car_door_a_bit 2@ {door} CarDoor.RightRearDoor {value} 28@
if 
  1.0 > 27@
goto_if_false @DRONEOP_20030
goto @DRONEOP_19722

:DRONEOP_20030
if 
  9@ == 0
goto_if_false @DRONEOP_20190
control_car_door 2@ {door} CarDoor.LeftRearDoor {state} CarDoorState.Intact {angle} 0.0
control_car_door 2@ {door} CarDoor.RightRearDoor {state} CarDoorState.Intact {angle} 0.0
open_car_door_a_bit 2@ {door} CarDoor.LeftRearDoor {value} 0.0
open_car_door_a_bit 2@ {door} CarDoor.RightRearDoor {value} 0.0
10@ = get_vehicle_pointer 2@
10@ += 312
22@ = 84
22@ += 4
call_method 5202976 {struct} 10@ {numArgs} 2 {pop} 0 {args} 0.0 22@ 
22@ = 84
22@ += 5
call_method 5202976 {struct} 10@ {numArgs} 2 {pop} 0 {args} 0.0 22@ 

:DRONEOP_20190
return 

:DRONEOP_20192
21@ = 208
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_20349
request_model #DODO
load_all_models_now 
if 
  has_model_loaded #DODO
goto_if_false @DRONEOP_20349
10@ = create_car #DODO {x} 12@ {y} 13@ {z} 14@
set_car_collision 10@ {state} False
set_car_proofs 10@ {bulletProof} True {fireProof} True {explosionProof} True {collisionProof} True {meleeProof} True
set_car_engine_on 10@ {state} True
mark_model_as_no_longer_needed #DODO
23@ = get_vehicle_pointer 10@
23@ += 1060
write_memory 23@ {size} 1 {value} 15 {vp} False
set_lvar_int_to_lvar_int 22@ = 10@
21@ = 472
gosub @DRONEOP_524

:DRONEOP_20349
return 

:DRONEOP_20351
21@ = 472
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 10@ = 22@
if 
  10@ > 0
goto_if_false @DRONEOP_21202
if 
  does_vehicle_exist 10@
goto_if_false @DRONEOP_21202
27@ = sin 11@
28@ = cos 11@
set_lvar_float_to_lvar_float 31@ = 11@
21@ = 64
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_20525
27@ *= -1.0
28@ *= -1.0
31@ += 180.0
if 
  31@ >= 360.0
goto_if_false @DRONEOP_20525
31@ -= 360.0

:DRONEOP_20525
21@ = 224
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 29@ = 27@
mult_float_lvar_by_float_lvar 29@ *= 19@
add_float_lvar_to_float_lvar 29@ += 12@
set_lvar_float_to_lvar_float 30@ = 28@
mult_float_lvar_by_float_lvar 30@ *= 19@
30@ *= -1.0
add_float_lvar_to_float_lvar 30@ += 13@
21@ = 248
gosub @DRONEOP_494
add_float_lvar_to_float_lvar 19@ += 14@
set_car_coordinates 10@ {x} 29@ {y} 30@ {z} 19@
set_car_heading 10@ {heading} 31@
21@ = 392
gosub @DRONEOP_494
set_car_forward_speed 10@ {forwardSpeed} 19@
23@ = get_vehicle_pointer 10@
23@ += 1060
write_memory 23@ {size} 1 {value} 15 {vp} False
21@ = 392
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 29@ = 19@
21@ = 156
gosub @DRONEOP_494
sub_float_lvar_from_float_lvar 29@ -= 19@
set_lvar_float_to_lvar_float 30@ = 19@
21@ = 160
gosub @DRONEOP_494
sub_float_lvar_from_float_lvar 19@ -= 30@
if 
  19@ > 0.1
goto_if_false @DRONEOP_20806
div_float_lvar_by_float_lvar 29@ /= 19@
goto @DRONEOP_20816

:DRONEOP_20806
29@ = 1.0

:DRONEOP_20816
if 
  0.0 > 29@
goto_if_false @DRONEOP_20847
29@ = 0.0

:DRONEOP_20847
if 
  29@ > 1.0
goto_if_false @DRONEOP_20878
29@ = 1.0

:DRONEOP_20878
21@ = 844
gosub @DRONEOP_494
mult_float_lvar_by_float_lvar 29@ *= 19@
30@ = cos 29@
19@ = sin 29@
set_lvar_float_to_lvar_float 29@ = 19@
27@ = sin 31@
28@ = cos 31@
23@ = get_vehicle_pointer 10@
23@ += 20
23@ = read_memory 23@ {size} 4 {vp} False
if 
  23@ > 0
goto_if_false @DRONEOP_21202
23@ += 16
set_lvar_float_to_lvar_float 31@ = 27@
mult_float_lvar_by_float_lvar 31@ *= 30@
31@ *= -1.0
write_memory 23@ {size} 4 {value} 31@ {vp} False
23@ += 4
set_lvar_float_to_lvar_float 31@ = 28@
mult_float_lvar_by_float_lvar 31@ *= 30@
write_memory 23@ {size} 4 {value} 31@ {vp} False
23@ += 4
set_lvar_float_to_lvar_float 31@ = 29@
31@ *= -1.0
write_memory 23@ {size} 4 {value} 31@ {vp} False
23@ += 8
set_lvar_float_to_lvar_float 31@ = 27@
mult_float_lvar_by_float_lvar 31@ *= 29@
31@ *= -1.0
write_memory 23@ {size} 4 {value} 31@ {vp} False
23@ += 4
set_lvar_float_to_lvar_float 31@ = 28@
mult_float_lvar_by_float_lvar 31@ *= 29@
write_memory 23@ {size} 4 {value} 31@ {vp} False
23@ += 4
write_memory 23@ {size} 4 {value} 30@ {vp} False

:DRONEOP_21202
return 

:DRONEOP_21204
21@ = 472
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 10@ = 22@
if 
  10@ > 0
goto_if_false @DRONEOP_21316
if 
  does_vehicle_exist 10@
goto_if_false @DRONEOP_21294
23@ = get_vehicle_pointer 10@
23@ += 1060
write_memory 23@ {size} 1 {value} 255 {vp} False
delete_car 10@

:DRONEOP_21294
22@ = 0
21@ = 472
gosub @DRONEOP_524

:DRONEOP_21316
return 

:DRONEOP_21318
21@ = 72
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 76
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 80
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@
21@ = 1328
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_21486
21@ = 872
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 876
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 880
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@

:DRONEOP_21486
21@ = 116
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_21719
21@ = 220
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
20@ *= 4.0
set_lvar_float_to_lvar_float 19@ = 29@
add_float_lvar_to_float_lvar 19@ += 20@
add_float_lvar_to_float_lvar 20@ += 30@
21@ = 120
gosub @DRONEOP_464
22@ /= 2
draw_rect 27@ {y} 28@ {width} 19@ {height} 20@ {r} 25@ {g} 26@ {b} 23@ {a} 22@
21@ = 220
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
20@ *= 2.0
set_lvar_float_to_lvar_float 19@ = 29@
add_float_lvar_to_float_lvar 19@ += 20@
add_float_lvar_to_float_lvar 20@ += 30@
21@ = 120
gosub @DRONEOP_464
draw_rect 27@ {y} 28@ {width} 19@ {height} 20@ {r} 25@ {g} 26@ {b} 23@ {a} 22@

:DRONEOP_21719
21@ = 84
gosub @DRONEOP_464
draw_rect 27@ {y} 28@ {width} 29@ {height} 30@ {r} 25@ {g} 26@ {b} 23@ {a} 22@
return 

:DRONEOP_21761
21@ = 88
gosub @DRONEOP_464
set_text_font 22@
set_text_proportional True
21@ = 188
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
21@ = 192
gosub @DRONEOP_494
if 
  9@ == 1
goto_if_false @DRONEOP_21860
20@ *= 1.6
19@ *= 1.6

:DRONEOP_21860
if 
  9@ == 2
goto_if_false @DRONEOP_21916
21@ = 236
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
21@ = 240
gosub @DRONEOP_494

:DRONEOP_21916
set_text_scale 20@ {heightScale} 19@
21@ = 92
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 72
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 76
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 80
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@
21@ = 84
gosub @DRONEOP_464
set_text_colour 25@ {green} 26@ {blue} 23@ {alpha} 22@
21@ = 116
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_22150
21@ = 124
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 120
gosub @DRONEOP_464
if 
  24@ > 0
goto_if_false @DRONEOP_22196
set_text_edge 24@ {red} 25@ {green} 26@ {blue} 23@ {alpha} 22@
goto @DRONEOP_22196

:DRONEOP_22150
21@ = 84
gosub @DRONEOP_464
if 
  24@ > 0
goto_if_false @DRONEOP_22196
set_text_edge 24@ {red} 0 {green} 0 {blue} 0 {alpha} 22@

:DRONEOP_22196
if 
  8@ == 1
goto_if_false @DRONEOP_22218
set_text_centre True

:DRONEOP_22218
if 
  8@ == 2
goto_if_false @DRONEOP_22240
set_text_right_justify True

:DRONEOP_22240
return 

:DRONEOP_22242
use_text_commands True
gosub @DRONEOP_22311
gosub @DRONEOP_24306
gosub @DRONEOP_25093
gosub @DRONEOP_25755
gosub @DRONEOP_26566
gosub @DRONEOP_27288
gosub @DRONEOP_37043
gosub @DRONEOP_23571
gosub @DRONEOP_27841
return 

:DRONEOP_22311
29@ = 8.0
30@ = 1.0
28@ = 224.0
27@ = 310.0
gosub @DRONEOP_21318
27@ = 330.0
gosub @DRONEOP_21318
29@ = 0.8
30@ = 8.0
27@ = 320.0
28@ = 213.0
gosub @DRONEOP_21318
28@ = 235.0
gosub @DRONEOP_21318
24@ = read_memory 12677188 {size} 4 {vp} False
25@ = read_memory 12677192 {size} 4 {vp} False
cset_lvar_float_to_lvar_int 27@ =# 24@
cset_lvar_float_to_lvar_int 28@ =# 25@
if 
  28@ > 1.0
goto_if_false @DRONEOP_22519
div_float_lvar_by_float_lvar 27@ /= 28@
goto @DRONEOP_22529

:DRONEOP_22519
27@ = 1.3333

:DRONEOP_22529
27@ *= 0.7
set_lvar_float_to_lvar_float 19@ = 27@
21@ = 1312
gosub @DRONEOP_554
21@ = 1280
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_22694
19@ = 180.0
21@ = 1316
gosub @DRONEOP_554
21@ = 1312
gosub @DRONEOP_494
19@ *= 135.0
21@ = 1320
gosub @DRONEOP_554
19@ = 24.0
21@ = 1324
gosub @DRONEOP_554
gosub @DRONEOP_23109
return 

:DRONEOP_22694
21@ = 408
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_22837
21@ = 836
gosub @DRONEOP_494
21@ = 1316
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 20@ = 19@
21@ = 1312
gosub @DRONEOP_494
mult_float_lvar_by_float_lvar 19@ *= 20@
21@ = 1320
gosub @DRONEOP_554
19@ = 12.0
21@ = 1324
gosub @DRONEOP_554
gosub @DRONEOP_23109
return 

:DRONEOP_22837
21@ = 72
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@
21@ = 76
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 80
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 84
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
29@ = 1.8
30@ = 1.6
10@ = 0

:DRONEOP_22952
cset_lvar_float_to_lvar_int 31@ =# 10@
31@ *= 7.5
27@ = cos 31@
28@ = sin 31@
27@ *= 72.0
27@ += 320.0
21@ = 1312
gosub @DRONEOP_494
19@ *= 72.0
mult_float_lvar_by_float_lvar 28@ *= 19@
28@ += 224.0
draw_rect 27@ {y} 28@ {width} 29@ {height} 30@ {r} 23@ {g} 24@ {b} 25@ {a} 26@
10@ += 1
if 
  48 > 10@
goto_if_false @DRONEOP_23107
goto @DRONEOP_22952

:DRONEOP_23107
return 

:DRONEOP_23109
21@ = 1324
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 29@ = 19@
30@ = 1.0
21@ = 1316
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 31@ = 19@
set_lvar_float_to_lvar_float 19@ = 29@
19@ /= 2.0
sub_float_lvar_from_float_lvar 31@ -= 19@
21@ = 1320
gosub @DRONEOP_494
28@ = 224.0
sub_float_lvar_from_float_lvar 28@ -= 19@
27@ = 320.0
sub_float_lvar_from_float_lvar 27@ -= 31@
gosub @DRONEOP_21318
27@ = 320.0
add_float_lvar_to_float_lvar 27@ += 31@
gosub @DRONEOP_21318
21@ = 1320
gosub @DRONEOP_494
28@ = 224.0
add_float_lvar_to_float_lvar 28@ += 19@
gosub @DRONEOP_21318
27@ = 320.0
sub_float_lvar_from_float_lvar 27@ -= 31@
gosub @DRONEOP_21318
21@ = 1324
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 30@ = 19@
29@ = 0.8
21@ = 1320
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 31@ = 19@
set_lvar_float_to_lvar_float 19@ = 30@
19@ /= 2.0
sub_float_lvar_from_float_lvar 31@ -= 19@
21@ = 1316
gosub @DRONEOP_494
27@ = 320.0
sub_float_lvar_from_float_lvar 27@ -= 19@
28@ = 224.0
sub_float_lvar_from_float_lvar 28@ -= 31@
gosub @DRONEOP_21318
28@ = 224.0
add_float_lvar_to_float_lvar 28@ += 31@
gosub @DRONEOP_21318
21@ = 1316
gosub @DRONEOP_494
27@ = 320.0
add_float_lvar_to_float_lvar 27@ += 19@
gosub @DRONEOP_21318
28@ = 224.0
sub_float_lvar_from_float_lvar 28@ -= 31@
gosub @DRONEOP_21318
return 

:DRONEOP_23571
21@ = 1284
gosub @DRONEOP_464
23@ = get_game_timer 
if 
  is_int_lvar_greater_than_int_lvar 22@ > 23@
goto_if_false @DRONEOP_24208
23@ /= 125
set_lvar_int_to_lvar_int 24@ = 23@
24@ /= 2
24@ *= 2
if 
  is_int_lvar_equal_to_int_lvar 23@ == 24@
goto_if_false @DRONEOP_24208
21@ = 1288
gosub @DRONEOP_464
if 
  22@ == 2
goto_if_false @DRONEOP_23719
string_format 4@ {format} "MISSILES LEFT"
goto @DRONEOP_23778

:DRONEOP_23719
if 
  22@ == 1
goto_if_false @DRONEOP_23759
string_format 4@ {format} "NO LOCK"
goto @DRONEOP_23778

:DRONEOP_23759
string_format 4@ {format} "NO MISSILES"

:DRONEOP_23778
add_text_label 'DRN24' {text} 4@
22@ = 1
21@ = 1328
gosub @DRONEOP_524
27@ = 320.0
28@ = 98.0
29@ = 150.0
30@ = 1.0
gosub @DRONEOP_21318
28@ = 126.0
gosub @DRONEOP_21318
27@ = 245.0
28@ = 112.0
29@ = 0.8
30@ = 28.0
gosub @DRONEOP_21318
27@ = 395.0
gosub @DRONEOP_21318
22@ = 0
21@ = 1328
gosub @DRONEOP_524
27@ = 320.0
28@ = 103.0
8@ = 1
9@ = 1
gosub @DRONEOP_21761
21@ = 872
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 876
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 880
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@
set_text_colour 25@ {green} 26@ {blue} 23@ {alpha} 255
21@ = 116
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_24191
21@ = 124
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 120
gosub @DRONEOP_464
if 
  24@ > 0
goto_if_false @DRONEOP_24191
set_text_edge 24@ {red} 25@ {green} 26@ {blue} 23@ {alpha} 22@

:DRONEOP_24191
display_text 27@ {offsetTop} 28@ {key} 'DRN24'

:DRONEOP_24208
return 

:DRONEOP_24210
21@ = 852
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_24304
21@ = 1280
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_24290
22@ = 1
goto @DRONEOP_24297

:DRONEOP_24290
22@ = 0

:DRONEOP_24297
gosub @DRONEOP_524

:DRONEOP_24304
return 

:DRONEOP_24306
set_lvar_float_to_lvar_float 27@ = 15@
sub_float_lvar_from_float_lvar 27@ -= 12@
set_lvar_float_to_lvar_float 28@ = 16@
sub_float_lvar_from_float_lvar 28@ -= 13@
31@ = get_heading_from_vector_2d 27@ {y} 28@
31@ *= -1.0
31@ += 360.0
if 
  31@ >= 360.0
goto_if_false @DRONEOP_24400
31@ -= 360.0

:DRONEOP_24400
cset_lvar_int_to_lvar_float 8@ =# 31@
27@ = 320.0
28@ = 46.0
29@ = 160.0
30@ = 1.0
gosub @DRONEOP_21318
28@ = 50.0
29@ = 0.8
30@ = 7.0
gosub @DRONEOP_21318
string_format 4@ {format} "%03d" {args} 8@ 
add_text_label 'DRN01' {text} 4@
27@ = 320.0
28@ = 22.0
8@ = 1
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN01'
cset_lvar_int_to_lvar_float 10@ =# 31@
10@ /= 10
10@ *= 10
set_lvar_int_to_lvar_int 22@ = 10@
22@ += 40
21@ = 464
gosub @DRONEOP_524
10@ -= 30

:DRONEOP_24638
set_lvar_int_to_lvar_int 24@ = 10@
cset_lvar_float_to_lvar_int 27@ =# 24@
sub_float_lvar_from_float_lvar 27@ -= 31@
if and
  40.0 >= 27@
  27@ >= -40.0
goto_if_false @DRONEOP_25050
27@ *= 2.0
27@ += 320.0
if 
  0 > 24@
goto_if_false @DRONEOP_24739
24@ += 360

:DRONEOP_24739
if 
  24@ >= 360
goto_if_false @DRONEOP_24766
24@ -= 360

:DRONEOP_24766
set_lvar_int_to_lvar_int 25@ = 24@
25@ /= 90
25@ *= 90
29@ = 0.8
if 
  is_int_lvar_equal_to_int_lvar 25@ == 24@
goto_if_false @DRONEOP_25023
if 
  24@ == 0
goto_if_false @DRONEOP_24844
string_format 4@ {format} "N"

:DRONEOP_24844
if 
  24@ == 90
goto_if_false @DRONEOP_24871
string_format 4@ {format} "E"

:DRONEOP_24871
if 
  24@ == 180
goto_if_false @DRONEOP_24899
string_format 4@ {format} "S"

:DRONEOP_24899
if 
  24@ == 270
goto_if_false @DRONEOP_24927
string_format 4@ {format} "W"

:DRONEOP_24927
28@ = 41.0
30@ = 10.0
gosub @DRONEOP_21318
add_text_label 'DRN02' {text} 4@
28@ = 52.0
8@ = 1
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN02'
goto @DRONEOP_25050

:DRONEOP_25023
28@ = 43.0
30@ = 5.0
gosub @DRONEOP_21318

:DRONEOP_25050
10@ += 10
21@ = 464
gosub @DRONEOP_464
if 
  is_int_lvar_greater_than_int_lvar 10@ > 22@
goto_if_false @DRONEOP_24638
return 

:DRONEOP_25093
21@ = 448
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
set_lvar_float_to_lvar_float 27@ = 14@
mult_float_lvar_by_float_lvar 27@ *= 20@
cset_lvar_int_to_lvar_float 24@ =# 27@
string_format 4@ {format} "%d MSL" {args} 24@ 
add_text_label 'DRN03' {text} 4@
27@ = 620.0
28@ = 16.0
8@ = 2
9@ = 1
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN03'
string_format 4@ {format} "ACFT"
add_text_label 'DRN04' {text} 4@
28@ = 40.0
8@ = 2
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN04'
cset_lvar_int_to_lvar_float 24@ =# 12@
cset_lvar_int_to_lvar_float 25@ =# 13@
string_format 4@ {format} "X %d  Y %d" {args} 24@ 25@ 
add_text_label 'DRN05' {text} 4@
28@ = 52.0
8@ = 2
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN05'
27@ = 360.0
sub_float_lvar_from_float_lvar 27@ -= 11@
21@ = 64
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_25465
27@ += 180.0

:DRONEOP_25465
if 
  27@ >= 360.0
goto_if_false @DRONEOP_25503
27@ -= 360.0
goto @DRONEOP_25465

:DRONEOP_25503
cset_lvar_int_to_lvar_float 24@ =# 27@
string_format 4@ {format} "HDG %03d" {args} 24@ 
add_text_label 'DRN06' {text} 4@
27@ = 620.0
28@ = 64.0
8@ = 2
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN06'
21@ = 456
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 14@
sub_float_lvar_from_float_lvar 27@ -= 19@
21@ = 448
gosub @DRONEOP_494
mult_float_lvar_by_float_lvar 27@ *= 19@
cset_lvar_int_to_lvar_float 24@ =# 27@
string_format 4@ {format} "%d AGL" {args} 24@ 
add_text_label 'DRN07' {text} 4@
27@ = 620.0
28@ = 76.0
8@ = 2
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN07'
return 

:DRONEOP_25755
21@ = 400
gosub @DRONEOP_494
cset_lvar_int_to_lvar_float 24@ =# 19@
21@ = 404
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_25836
string_format 4@ {format} "x%d  NV" {args} 24@ 
goto @DRONEOP_25898

:DRONEOP_25836
if 
  22@ == 2
goto_if_false @DRONEOP_25880
string_format 4@ {format} "x%d  WHT" {args} 24@ 
goto @DRONEOP_25898

:DRONEOP_25880
string_format 4@ {format} "x%d  TV" {args} 24@ 

:DRONEOP_25898
add_text_label 'DRN08' {text} 4@
27@ = 20.0
28@ = 120.0
8@ = 0
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN08'
21@ = 392
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
21@ = 452
gosub @DRONEOP_494
mult_float_lvar_by_float_lvar 27@ *= 19@
cset_lvar_int_to_lvar_float 24@ =# 27@
21@ = 60
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_26084
string_format 4@ {format} "SPD %d KTS" {args} 24@ 
goto @DRONEOP_26106

:DRONEOP_26084
string_format 4@ {format} "SPD %d KM/H" {args} 24@ 

:DRONEOP_26106
add_text_label 'DRN09' {text} 4@
27@ = 20.0
28@ = 132.0
8@ = 0
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN09'
21@ = 388
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
21@ = 448
gosub @DRONEOP_494
mult_float_lvar_by_float_lvar 27@ *= 19@
cset_lvar_int_to_lvar_float 24@ =# 27@
21@ = 60
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_26291
string_format 4@ {format} "RAD %d FT" {args} 24@ 
goto @DRONEOP_26310

:DRONEOP_26291
string_format 4@ {format} "RAD %d M" {args} 24@ 

:DRONEOP_26310
add_text_label 'DRN10' {text} 4@
27@ = 20.0
28@ = 144.0
8@ = 0
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN10'
set_lvar_float_to_lvar_float 27@ = 14@
sub_float_lvar_from_float_lvar 27@ -= 17@
27@ *= -1.0
28@ = get_distance_between_coords_2d 12@ {fromY} 13@ {toX} 15@ {toZ} 16@
31@ = get_heading_from_vector_2d 27@ {y} 28@
if 
  31@ > 180.0
goto_if_false @DRONEOP_26467
31@ -= 360.0

:DRONEOP_26467
cset_lvar_int_to_lvar_float 24@ =# 31@
string_format 4@ {format} "EL -%d" {args} 24@ 
add_text_label 'DRN11' {text} 4@
27@ = 20.0
28@ = 156.0
8@ = 0
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN11'
return 

:DRONEOP_26566
string_format 4@ {format} "TGT"
add_text_label 'DRN12' {text} 4@
27@ = 620.0
28@ = 318.0
8@ = 2
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN12'
cset_lvar_int_to_lvar_float 24@ =# 15@
cset_lvar_int_to_lvar_float 25@ =# 16@
string_format 4@ {format} "X %d  Y %d" {args} 24@ 25@ 
add_text_label 'DRN13' {text} 4@
27@ = 620.0
28@ = 330.0
8@ = 2
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN13'
21@ = 448
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 17@
mult_float_lvar_by_float_lvar 27@ *= 19@
cset_lvar_int_to_lvar_float 24@ =# 27@
string_format 4@ {format} "ELV %d" {args} 24@ 
add_text_label 'DRN14' {text} 4@
27@ = 620.0
28@ = 342.0
8@ = 2
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN14'
set_lvar_float_to_lvar_float 27@ = 15@
sub_float_lvar_from_float_lvar 27@ -= 12@
set_lvar_float_to_lvar_float 28@ = 16@
sub_float_lvar_from_float_lvar 28@ -= 13@
31@ = get_heading_from_vector_2d 27@ {y} 28@
31@ *= -1.0
31@ += 360.0
if 
  31@ >= 360.0
goto_if_false @DRONEOP_26983
31@ -= 360.0

:DRONEOP_26983
cset_lvar_int_to_lvar_float 24@ =# 31@
string_format 4@ {format} "BRG %03d" {args} 24@ 
add_text_label 'DRN15' {text} 4@
27@ = 620.0
28@ = 354.0
8@ = 2
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN15'
27@ = get_distance_between_coords_3d 12@ {fromY} 13@ {fromZ} 14@ {toX} 15@ {toY} 16@ {toZ} 17@
21@ = 448
gosub @DRONEOP_494
mult_float_lvar_by_float_lvar 27@ *= 19@
cset_lvar_int_to_lvar_float 24@ =# 27@
21@ = 60
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_27195
string_format 4@ {format} "RNG %d FT" {args} 24@ 
goto @DRONEOP_27214

:DRONEOP_27195
string_format 4@ {format} "RNG %d M" {args} 24@ 

:DRONEOP_27214
add_text_label 'DRN16' {text} 4@
27@ = 620.0
28@ = 366.0
8@ = 2
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN16'
return 

:DRONEOP_27288
24@, 25@ = get_time_of_day 
string_format 4@ {format} "%02d:%02d" {args} 24@ 25@ 
add_text_label 'DRN17' {text} 4@
27@ = 320.0
28@ = 384.0
8@ = 1
9@ = 1
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN17'
21@ = 412
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 408
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_27483
string_format 4@ {format} "FIM-92 STINGER x%d" {args} 24@ 
goto @DRONEOP_27569

:DRONEOP_27483
if 
  22@ == 2
goto_if_false @DRONEOP_27538
string_format 4@ {format} "AGM-176 GRIFFIN x%d" {args} 24@ 
goto @DRONEOP_27569

:DRONEOP_27538
string_format 4@ {format} "AGM-114 HELLFIRE x%d" {args} 24@ 

:DRONEOP_27569
add_text_label 'DRN18' {text} 4@
27@ = 20.0
28@ = 378.0
8@ = 0
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN18'
gosub @DRONEOP_36350
add_text_label 'DRN19' {text} 4@
27@ = 20.0
28@ = 390.0
8@ = 0
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN19'
return 

:DRONEOP_27722
21@ = 232
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@
22@ = get_game_timer 
add_int_lvar_to_int_lvar 22@ += 23@
if 
  22@ == 0
goto_if_false @DRONEOP_27783
22@ = 1

:DRONEOP_27783
21@ = 496
gosub @DRONEOP_524
return 

:DRONEOP_27800
gosub @DRONEOP_464
if or
  48 > 22@
  22@ > 90
goto_if_false @DRONEOP_27839
22@ = 63

:DRONEOP_27839
return 

:DRONEOP_27841
21@ = 496
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_28900
23@ = get_game_timer 
if 
  is_int_lvar_greater_than_int_lvar 23@ > 22@
goto_if_false @DRONEOP_27914
22@ = 0
gosub @DRONEOP_524
return 

:DRONEOP_27914
21@ = 240
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
20@ *= 14.5
27@ = 320.0
28@ = 290.0
add_float_lvar_to_float_lvar 28@ += 20@
29@ = 300.0
set_lvar_float_to_lvar_float 30@ = 20@
30@ *= 2.0
30@ += 8.0
draw_rect 27@ {y} 28@ {width} 29@ {height} 30@ {r} 0 {g} 0 {b} 0 {a} 110
21@ = 48
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 52
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 25@ = 22@
string_format 4@ {format} "MOUSE aim   WHEEL zoom   %c vision   %c aim at van" {args} 24@ 25@ 
add_text_label 'DRN20' {text} 4@
gosub @DRONEOP_28902
28@ = 290.0
8@ = 1
9@ = 2
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN20'
21@ = 20
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 16
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 24
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 28
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 8@ = 22@
21@ = 32
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 9@ = 22@
21@ = 36
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 10@ = 22@
string_format 4@ {format} "%c/%c altitude   %c/%c radius   %c/%c speed" {args} 24@ 25@ 26@ 8@ 9@ 10@ 
add_text_label 'DRN21' {text} 4@
21@ = 240
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 28@ = 19@
28@ *= 10.0
28@ += 290.0
8@ = 1
9@ = 2
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN21'
21@ = 228
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 56
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 252
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 852
gosub @DRONEOP_464
if and
  26@ == 1
  22@ == 2
goto_if_false @DRONEOP_28689
string_format 4@ {format} "LMB fire   RMB armed / photo   %c controls   %c exit" {args} 24@ 25@ 
goto @DRONEOP_28805

:DRONEOP_28689
21@ = 252
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 852
gosub @DRONEOP_27800
set_lvar_int_to_lvar_int 8@ = 22@
string_format 4@ {format} "%c fire   %c armed / photo   %c controls   %c exit" {args} 26@ 8@ 24@ 25@ 

:DRONEOP_28805
add_text_label 'DRN22' {text} 4@
21@ = 240
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 28@ = 19@
28@ *= 20.0
28@ += 290.0
8@ = 1
9@ = 2
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN22'

:DRONEOP_28900
return 

:DRONEOP_28902
27@ = 320.0
return 

:DRONEOP_28914
set_lvar_int_to_lvar_int 3@ = 0@
3@ += 944
write_memory 3@ {size} 4 {value} 27@ {vp} False
3@ += 4
write_memory 3@ {size} 4 {value} 28@ {vp} False
3@ += 4
write_memory 3@ {size} 4 {value} 29@ {vp} False
set_lvar_int_to_lvar_int 21@ = 0@
21@ += 944
set_lvar_int_to_lvar_int 25@ = 0@
25@ += 960
set_lvar_int_to_lvar_int 26@ = 0@
26@ += 976
set_lvar_int_to_lvar_int 22@ = 0@
22@ += 980
call_function_return 7392816 {numArgs} 6 {pop} 6 {args} 0 {var_funcRet} 0 22@ 26@ 25@ 21@ 22@ 
27@ = read_memory 25@ {size} 4 {vp} False
25@ += 4
28@ = read_memory 25@ {size} 4 {vp} False
25@ += 4
29@ = read_memory 25@ {size} 4 {vp} False
22@ = 0
if 
  29@ > 1.0
goto_if_false @DRONEOP_29160
22@ = 1

:DRONEOP_29160
25@ = read_memory 12677188 {size} 4 {vp} False
if 
  25@ > 0
goto_if_false @DRONEOP_29276
cset_lvar_float_to_lvar_int 19@ =# 25@
27@ *= 640.0
div_float_lvar_by_float_lvar 27@ /= 19@
25@ = read_memory 12677192 {size} 4 {vp} False
if 
  25@ > 0
goto_if_false @DRONEOP_29276
cset_lvar_float_to_lvar_int 19@ =# 25@
28@ *= 448.0
div_float_lvar_by_float_lvar 28@ /= 19@

:DRONEOP_29276
return 

:DRONEOP_29278
21@ = 1280
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_29726
21@ = 408
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_29726
21@ = 412
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_29726
8@ = -1
21@ = 836
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 31@ = 19@
21@ = 840
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
23@ = 0

:DRONEOP_29437
if 
  24@ = get_random_car_in_sphere_no_save_recursive 12@ {y} 13@ {z} 14@ {radius} 20@ {findNext} 23@ {skipWrecked} True
goto_if_false @DRONEOP_29708
23@ = 1
21@ = 472
gosub @DRONEOP_464
if 
  is_int_lvar_equal_to_int_lvar 22@ == 24@
goto_if_false @DRONEOP_29518
goto @DRONEOP_29437

:DRONEOP_29518
25@ = get_car_model 24@
if or
  is_this_model_a_heli 25@
  is_this_model_a_plane 25@
goto_if_false @DRONEOP_29437
27@, 28@, 29@ = get_car_coordinates 24@
30@ = get_ground_z_for_3d_coord 27@ {y} 28@ {z} 29@
30@ += 3.0
if 
  is_float_lvar_greater_than_float_lvar 29@ > 30@
goto_if_false @DRONEOP_29437
gosub @DRONEOP_28914
if 
  22@ == 1
goto_if_false @DRONEOP_29437
29@ = 320.0
19@ = 224.0
30@ = get_distance_between_coords_2d 27@ {fromY} 28@ {toX} 29@ {toZ} 19@
if 
  is_float_lvar_greater_than_float_lvar 31@ > 30@
goto_if_false @DRONEOP_29437
set_lvar_float_to_lvar_float 31@ = 30@
set_lvar_int_to_lvar_int 8@ = 24@
goto @DRONEOP_29437

:DRONEOP_29708
if 
  8@ == -1
goto_if_false @DRONEOP_29772

:DRONEOP_29726
22@ = -1
21@ = 928
gosub @DRONEOP_524
22@ = 0
21@ = 936
gosub @DRONEOP_524
return 

:DRONEOP_29772
24@ = get_game_timer 
21@ = 928
gosub @DRONEOP_464
if 
  is_int_lvar_equal_to_int_lvar 22@ == 8@
goto_if_false @DRONEOP_29925
21@ = 936
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_29993
21@ = 932
gosub @DRONEOP_464
sub_int_lvar_from_int_lvar 24@ -= 22@
21@ = 832
gosub @DRONEOP_464
if 
  is_int_lvar_greater_or_equal_to_int_lvar 24@ >= 22@
goto_if_false @DRONEOP_29993
22@ = 1
21@ = 936
gosub @DRONEOP_524
return 

:DRONEOP_29925
set_lvar_int_to_lvar_int 22@ = 8@
21@ = 928
gosub @DRONEOP_524
set_lvar_int_to_lvar_int 22@ = 24@
21@ = 932
gosub @DRONEOP_524
22@ = 0
21@ = 936
gosub @DRONEOP_524

:DRONEOP_29993
return 

:DRONEOP_29995
21@ = 252
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_31280
21@ = 1280
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_31282
21@ = 412
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_31201
21@ = 900
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_31280
24@ = get_game_timer 
21@ = 896
gosub @DRONEOP_464
if 
  is_int_lvar_greater_or_equal_to_int_lvar 24@ >= 22@
goto_if_false @DRONEOP_31280
if 
  has_model_loaded #MISSILE
goto_if_false @DRONEOP_31280
21@ = 408
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
23@ = get_ped_pointer $PLAYER_ACTOR
24@ = 19
25@ = 0
22@ = -1
21@ = 920
gosub @DRONEOP_524
if 
  26@ == 1
goto_if_false @DRONEOP_30367
21@ = 936
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_31215
21@ = 928
gosub @DRONEOP_464
if 
  does_vehicle_exist 22@
goto_if_false @DRONEOP_31215
21@ = 920
gosub @DRONEOP_524
27@, 28@, 29@ = get_car_coordinates 22@
goto @DRONEOP_30424

:DRONEOP_30367
set_lvar_float_to_lvar_float 27@ = 15@
set_lvar_float_to_lvar_float 28@ = 16@
set_lvar_float_to_lvar_float 29@ = 17@
if 
  26@ == 2
goto_if_false @DRONEOP_30424
23@ = get_vehicle_pointer 2@
24@ = 20

:DRONEOP_30424
set_lvar_float_to_lvar_float 19@ = 27@
21@ = 992
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 28@
21@ = 996
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 29@
21@ = 1000
gosub @DRONEOP_554
10@ = -1
8@ = 0

:DRONEOP_30507
set_lvar_int_to_lvar_int 3@ = 8@
3@ *= 36
3@ += 13144488
3@ += 16
22@ = read_memory 3@ {size} 1 {vp} False
if 
  22@ == 0
goto_if_false @DRONEOP_30584
set_lvar_int_to_lvar_int 10@ = 8@
goto @DRONEOP_30616

:DRONEOP_30584
8@ += 1
if 
  32 > 8@
goto_if_false @DRONEOP_31280
goto @DRONEOP_30507

:DRONEOP_30616
sub_float_lvar_from_float_lvar 27@ -= 12@
sub_float_lvar_from_float_lvar 28@ -= 13@
sub_float_lvar_from_float_lvar 29@ -= 14@
29@ += 3.0
30@ = get_distance_between_coords_3d 27@ {fromY} 28@ {fromZ} 29@ {toX} 0.0 {toY} 0.0 {toZ} 0.0
if 
  1.0 > 30@
goto_if_false @DRONEOP_30710
30@ = 1.0

:DRONEOP_30710
div_float_lvar_by_float_lvar 27@ /= 30@
div_float_lvar_by_float_lvar 28@ /= 30@
div_float_lvar_by_float_lvar 29@ /= 30@
set_lvar_float_to_lvar_float 19@ = 27@
21@ = 1300
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 28@
21@ = 1304
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 29@
21@ = 1308
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 27@ = 12@
set_lvar_float_to_lvar_float 28@ = 13@
set_lvar_float_to_lvar_float 29@ = 14@
29@ -= 3.0
set_lvar_int_to_lvar_int 3@ = 0@
3@ += 1300
call_function 7568512 {numArgs} 8 {pop} 8 {args} 25@ 3@ 0.0 29@ 28@ 27@ 24@ 23@ 
set_lvar_int_to_lvar_int 3@ = 10@
3@ *= 4
3@ += 13144336
9@ = read_memory 3@ {size} 4 {vp} False
if 
  9@ == 0
goto_if_false @DRONEOP_30948
return 

:DRONEOP_30948
set_lvar_int_to_lvar_int 3@ = 10@
3@ *= 36
3@ += 13144488
3@ += 16
22@ = read_memory 3@ {size} 1 {vp} False
if 
  22@ == 1
goto_if_false @DRONEOP_31280
set_lvar_int_to_lvar_int 22@ = 9@
21@ = 900
gosub @DRONEOP_524
set_lvar_int_to_lvar_int 22@ = 10@
21@ = 924
gosub @DRONEOP_524
22@ = get_game_timer 
21@ = 916
gosub @DRONEOP_524
22@ = 0
21@ = 1368
gosub @DRONEOP_524
25@ = 1
gosub @DRONEOP_34604
21@ = 412
gosub @DRONEOP_464
22@ -= 1
gosub @DRONEOP_524
26@ *= 4
21@ = 784
add_int_lvar_to_int_lvar 21@ += 26@
gosub @DRONEOP_464
23@ = get_game_timer 
add_int_lvar_to_int_lvar 22@ += 23@
21@ = 896
gosub @DRONEOP_524
return 

:DRONEOP_31201
22@ = 0
goto @DRONEOP_31222

:DRONEOP_31215
22@ = 1

:DRONEOP_31222
21@ = 1288
gosub @DRONEOP_524
21@ = 864
gosub @DRONEOP_464
23@ = get_game_timer 
add_int_lvar_to_int_lvar 22@ += 23@
21@ = 1284
gosub @DRONEOP_524

:DRONEOP_31280
return 

:DRONEOP_31282
24@ = get_game_timer 
21@ = 1332
gosub @DRONEOP_464
if 
  is_int_lvar_greater_or_equal_to_int_lvar 24@ >= 22@
goto_if_false @DRONEOP_31710
21@ = 1336
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_31710
22@ = read_memory 13150145 {size} 1 {vp} False
if 
  22@ == 0
goto_if_false @DRONEOP_31710
22@ = read_memory 12216368 {size} 1 {vp} False
21@ = 1340
gosub @DRONEOP_524
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 884
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_31476
write_memory 12216368 {size} 1 {value} 1 {vp} False
25@ = 1

:DRONEOP_31476
if 
  25@ == 0
goto_if_false @DRONEOP_31508
22@ = 0
goto @DRONEOP_31551

:DRONEOP_31508
22@ = 1
21@ = 1344
gosub @DRONEOP_464
22@ += 1
gosub @DRONEOP_524
22@ = 1

:DRONEOP_31551
21@ = 1352
gosub @DRONEOP_524
write_memory 13150145 {size} 1 {value} 1 {vp} False
22@ = 1
21@ = 1336
gosub @DRONEOP_524
21@ = 892
gosub @DRONEOP_464
add_int_lvar_to_int_lvar 22@ += 24@
21@ = 1332
gosub @DRONEOP_524
set_lvar_int_to_lvar_int 22@ = 24@
22@ += 2000
21@ = 1348
gosub @DRONEOP_524
21@ = 888
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_31710
gosub @DRONEOP_31883

:DRONEOP_31710
return 

:DRONEOP_31712
21@ = 1336
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_31828
22@ = read_memory 13150145 {size} 1 {vp} False
if 
  22@ == 0
goto_if_false @DRONEOP_31828

:DRONEOP_31777
21@ = 1340
gosub @DRONEOP_464
write_memory 12216368 {size} 1 {value} 22@ {vp} False
22@ = 0
21@ = 1336
gosub @DRONEOP_524

:DRONEOP_31828
return 

:DRONEOP_31830
21@ = 1336
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_31828
write_memory 13150145 {size} 1 {value} 0 {vp} False
goto @DRONEOP_31777

:DRONEOP_31883
call_method_return 5081280 {struct} 11925688 {numArgs} 2 {pop} 0 {args} 5 {var_funcRet} 143 22@ 
22@ = 255 & 22@
if 
  22@ == 0
goto_if_false @DRONEOP_31939
return 

:DRONEOP_31939
set_lvar_int_to_lvar_int 3@ = 0@
3@ += 1536
8@ = 0

:DRONEOP_31962
write_memory 3@ {size} 4 {value} 0 {vp} False
3@ += 4
8@ += 1
if 
  29 > 8@
goto_if_false @DRONEOP_32012
goto @DRONEOP_31962

:DRONEOP_32012
set_lvar_int_to_lvar_int 3@ = 0@
3@ += 1536
call_method 5176912 {struct} 3@ {numArgs} 14 {pop} 0 {args} 0 0.0 1 0 1.0 1.0 1.0 0.0 0.0 0.0 0.0 0 45 5 
call_method_return 5176080 {struct} 11938992 {numArgs} 1 {pop} 0 {args} 3@ {var_funcRet} 22@ 
return 

:DRONEOP_32120
21@ = 1776
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_33499
21@ = 412
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_33434
21@ = 900
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_33499
do_fade 600 {direction} Fade.Out
wait 650
gosub @DRONEOP_21204
22@ = read_memory 12045156 {size} 4 {vp} False
21@ = 1360
gosub @DRONEOP_524
21@ = 1788
gosub @DRONEOP_464
if 
  100 > 22@
goto_if_false @DRONEOP_32307
22@ = 100

:DRONEOP_32307
if 
  22@ > 400
goto_if_false @DRONEOP_32334
22@ = 400

:DRONEOP_32334
cset_lvar_float_to_lvar_int 19@ =# 22@
19@ /= 100.0
set_time_scale 19@
22@ = 0
21@ = 1364
gosub @DRONEOP_524
22@ = get_game_timer 
21@ = 1356
gosub @DRONEOP_524
draw_rect 320.0 {y} 224.0 {width} 700.0 {height} 500.0 {r} 0 {g} 0 {b} 0 {a} 255
do_fade 0 {direction} Fade.In

:DRONEOP_32436
use_text_commands True
draw_rect 320.0 {y} 224.0 {width} 700.0 {height} 500.0 {r} 0 {g} 0 {b} 0 {a} 255
21@ = 1356
gosub @DRONEOP_464
23@ = get_game_timer 
sub_int_lvar_from_int_lvar 23@ -= 22@
23@ /= 75
21@ = 1784
gosub @DRONEOP_464
22@ *= 60
if 
  is_int_lvar_greater_than_int_lvar 23@ > 22@
goto_if_false @DRONEOP_32555
set_lvar_int_to_lvar_int 23@ = 22@

:DRONEOP_32555
21@ = 1364
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 23@
sub_int_lvar_from_int_lvar 24@ -= 22@
if 
  24@ > 59
goto_if_false @DRONEOP_32611
24@ = 59

:DRONEOP_32611
add_int_lvar_to_int_lvar 22@ += 24@
gosub @DRONEOP_524

:DRONEOP_32626
if 
  24@ > 0
goto_if_false @DRONEOP_32727
22@ = read_memory 12045188 {size} 4 {vp} False
23@ = read_memory 11993436 {size} 4 {vp} False
sub_int_lvar_from_int_lvar 22@ -= 23@
22@ -= 1
write_memory 11993432 {size} 4 {value} 22@ {vp} False
call_function 5426960 {numArgs} 0 {pop} 0
24@ -= 1
goto @DRONEOP_32626

:DRONEOP_32727
24@, 25@ = get_time_of_day 
string_format 4@ {format} "REARMING   %02d:%02d" {args} 24@ 25@ 
add_text_label 'DRN26' {text} 4@
string_format 4@ {format} "DRONE RETURNING TO BASE"
add_text_label 'DRN25' {text} 4@
27@ = 320.0
28@ = 195.0
8@ = 1
9@ = 1
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN25'
28@ = 228.0
8@ = 1
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN26'
wait 0
21@ = 1364
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@
21@ = 1784
gosub @DRONEOP_464
22@ *= 60
if 
  is_int_lvar_greater_or_equal_to_int_lvar 23@ >= 22@
goto_if_false @DRONEOP_32436
22@ = read_memory 12045188 {size} 4 {vp} False
write_memory 11993432 {size} 4 {value} 22@ {vp} False
21@ = 1360
gosub @DRONEOP_494
if or
  0.05 > 19@
  19@ > 10.0
goto_if_false @DRONEOP_33086
19@ = 1.0

:DRONEOP_33086
set_time_scale 19@
21@ = 408
gosub @DRONEOP_464
22@ *= 4
21@ = 1760
add_int_lvar_to_int_lvar 21@ += 22@
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_33161
goto @DRONEOP_33168

:DRONEOP_33161
22@ = 1

:DRONEOP_33168
21@ = 412
gosub @DRONEOP_524
22@ = 0
21@ = 896
gosub @DRONEOP_524
21@ = 936
gosub @DRONEOP_524
21@ = 1284
gosub @DRONEOP_524
22@ = -1
21@ = 928
gosub @DRONEOP_524
22@ = generate_random_int_in_range 0 {max} 360
cset_lvar_float_to_lvar_int 11@ =# 22@
set_lvar_float_to_lvar_float 15@ = 5@
set_lvar_float_to_lvar_float 16@ = 6@
set_lvar_float_to_lvar_float 17@ = 7@
22@ = 1
21@ = 460
gosub @DRONEOP_524
18@ = 0.0
gosub @DRONEOP_16694
set_fixed_camera_position 12@ {y} 13@ {z} 14@ {upVecOffsetX} 0.0 {upVecOffsetY} 0.0 {upVecOffsetZ} 0.0
point_camera_at_point 15@ {y} 16@ {z} 17@ {switchStyle} SwitchType.JumpCut
gosub @DRONEOP_20192
draw_rect 320.0 {y} 224.0 {width} 700.0 {height} 500.0 {r} 0 {g} 0 {b} 0 {a} 255
do_fade 0 {direction} Fade.Out
wait 0
do_fade 800 {direction} Fade.In
return 

:DRONEOP_33434
22@ = 2
21@ = 1288
gosub @DRONEOP_524
21@ = 864
gosub @DRONEOP_464
23@ = get_game_timer 
add_int_lvar_to_int_lvar 22@ += 23@
21@ = 1284
gosub @DRONEOP_524

:DRONEOP_33499
return 

:DRONEOP_33501
21@ = 900
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 9@ = 22@
if 
  9@ == 0
goto_if_false @DRONEOP_33544
return 

:DRONEOP_33544
21@ = 924
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 10@ = 22@
set_lvar_int_to_lvar_int 3@ = 10@
3@ *= 4
3@ += 13144336
22@ = read_memory 3@ {size} 4 {vp} False
if 
  is_int_lvar_equal_to_int_lvar 22@ == 9@
goto_if_false @DRONEOP_34405
set_lvar_int_to_lvar_int 3@ = 10@
3@ *= 36
3@ += 13144488
3@ += 16
22@ = read_memory 3@ {size} 1 {vp} False
if 
  22@ == 1
goto_if_false @DRONEOP_34405
21@ = 1368
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_34403
24@ = get_game_timer 
21@ = 916
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 24@
sub_int_lvar_from_int_lvar 23@ -= 22@
if 
  15000 > 23@
goto_if_false @DRONEOP_33825
set_lvar_int_to_lvar_int 3@ = 10@
3@ *= 36
3@ += 13144488
3@ += 12
24@ += 2000
write_memory 3@ {size} 4 {value} 24@ {vp} False

:DRONEOP_33825
21@ = 408
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
if 
  26@ == 1
goto_if_false @DRONEOP_34296
21@ = 920
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
if 
  does_vehicle_exist 25@
goto_if_false @DRONEOP_34389
27@, 28@, 29@ = get_car_coordinates 25@
21@ = 904
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 30@ = 19@
21@ = 908
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 31@ = 19@
21@ = 912
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
20@ = get_distance_between_coords_3d 30@ {fromY} 31@ {fromZ} 20@ {toX} 27@ {toY} 28@ {toZ} 29@
21@ = 1748
gosub @DRONEOP_494
if 
  is_float_lvar_greater_than_float_lvar 19@ > 20@
goto_if_false @DRONEOP_34112
set_lvar_int_to_lvar_int 3@ = 10@
3@ *= 36
3@ += 13144488
3@ += 12
write_memory 3@ {size} 4 {value} 1 {vp} False
22@ = 1
21@ = 1368
gosub @DRONEOP_524
return 

:DRONEOP_34112
21@ = 940
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
if 
  20@ > 5.0
goto_if_false @DRONEOP_34166
20@ = 5.0

:DRONEOP_34166
20@ *= 50.0
3@ = get_vehicle_pointer 25@
3@ += 68
19@ = read_memory 3@ {size} 4 {vp} False
mult_float_lvar_by_float_lvar 19@ *= 20@
add_float_lvar_to_float_lvar 27@ += 19@
3@ += 4
19@ = read_memory 3@ {size} 4 {vp} False
mult_float_lvar_by_float_lvar 19@ *= 20@
add_float_lvar_to_float_lvar 28@ += 19@
3@ += 4
19@ = read_memory 3@ {size} 4 {vp} False
mult_float_lvar_by_float_lvar 19@ *= 20@
add_float_lvar_to_float_lvar 29@ += 19@
goto @DRONEOP_34320

:DRONEOP_34296
set_lvar_float_to_lvar_float 27@ = 15@
set_lvar_float_to_lvar_float 28@ = 16@
set_lvar_float_to_lvar_float 29@ = 17@

:DRONEOP_34320
set_lvar_float_to_lvar_float 19@ = 27@
21@ = 992
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 28@
21@ = 996
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 29@
21@ = 1000
gosub @DRONEOP_554

:DRONEOP_34389
25@ = 0
gosub @DRONEOP_34604

:DRONEOP_34403
return 

:DRONEOP_34405
21@ = 904
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
21@ = 908
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 28@ = 19@
21@ = 912
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 29@ = 19@
21@ = 408
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
22@ *= 4
21@ = 800
add_int_lvar_to_int_lvar 21@ += 22@
gosub @DRONEOP_464
if 
  22@ >= 0
goto_if_false @DRONEOP_34559
add_explosion 27@ {y} 28@ {z} 29@ {type} 22@

:DRONEOP_34559
gosub @DRONEOP_36007
21@ = 1388
gosub @DRONEOP_464
22@ += 1
gosub @DRONEOP_524
gosub @DRONEOP_36304
return 

:DRONEOP_34604
set_lvar_int_to_lvar_int 3@ = 9@
3@ += 20
8@ = read_memory 3@ {size} 4 {vp} False
if 
  8@ == 0
goto_if_false @DRONEOP_34651
return 

:DRONEOP_34651
set_lvar_int_to_lvar_int 3@ = 8@
3@ += 48
27@ = read_memory 3@ {size} 4 {vp} False
3@ += 4
28@ = read_memory 3@ {size} 4 {vp} False
3@ += 4
29@ = read_memory 3@ {size} 4 {vp} False
set_lvar_float_to_lvar_float 19@ = 27@
21@ = 904
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 28@
21@ = 908
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 29@
21@ = 912
gosub @DRONEOP_554
21@ = 992
gosub @DRONEOP_494
sub_float_lvar_from_float_lvar 19@ -= 27@
set_lvar_float_to_lvar_float 27@ = 19@
21@ = 996
gosub @DRONEOP_494
sub_float_lvar_from_float_lvar 19@ -= 28@
set_lvar_float_to_lvar_float 28@ = 19@
21@ = 1000
gosub @DRONEOP_494
sub_float_lvar_from_float_lvar 19@ -= 29@
set_lvar_float_to_lvar_float 29@ = 19@
30@ = get_distance_between_coords_3d 27@ {fromY} 28@ {fromZ} 29@ {toX} 0.0 {toY} 0.0 {toZ} 0.0
set_lvar_int_to_lvar_int 22@ = 26@
22@ *= 4
21@ = 768
add_int_lvar_to_int_lvar 21@ += 22@
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
set_lvar_float_to_lvar_float 19@ = 30@
if 
  20@ > 1.0
goto_if_false @DRONEOP_34990
div_float_lvar_by_float_lvar 19@ /= 20@

:DRONEOP_34990
21@ = 940
gosub @DRONEOP_554
if 
  30@ > 0.5
goto_if_false @DRONEOP_36005
div_float_lvar_by_float_lvar 27@ /= 30@
div_float_lvar_by_float_lvar 28@ /= 30@
div_float_lvar_by_float_lvar 29@ /= 30@
set_lvar_float_to_lvar_float 19@ = 27@
21@ = 1300
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 28@
21@ = 1304
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 29@
21@ = 1308
gosub @DRONEOP_554
if 
  25@ == 1
goto_if_false @DRONEOP_35144
goto @DRONEOP_35488

:DRONEOP_35144
21@ = 860
if 
  26@ == 1
goto_if_false @DRONEOP_35178
21@ = 1744

:DRONEOP_35178
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 30@ = 19@
mult_float_lvar_by_float_lvar 30@ *= 18@
if 
  30@ > 1.0
goto_if_false @DRONEOP_35232
30@ = 1.0

:DRONEOP_35232
set_lvar_int_to_lvar_int 3@ = 8@
3@ += 16
27@ = read_memory 3@ {size} 4 {vp} False
3@ += 4
28@ = read_memory 3@ {size} 4 {vp} False
3@ += 4
29@ = read_memory 3@ {size} 4 {vp} False
21@ = 1300
gosub @DRONEOP_494
sub_float_lvar_from_float_lvar 19@ -= 27@
mult_float_lvar_by_float_lvar 19@ *= 30@
add_float_lvar_to_float_lvar 27@ += 19@
21@ = 1304
gosub @DRONEOP_494
sub_float_lvar_from_float_lvar 19@ -= 28@
mult_float_lvar_by_float_lvar 19@ *= 30@
add_float_lvar_to_float_lvar 28@ += 19@
21@ = 1308
gosub @DRONEOP_494
sub_float_lvar_from_float_lvar 19@ -= 29@
mult_float_lvar_by_float_lvar 19@ *= 30@
add_float_lvar_to_float_lvar 29@ += 19@
31@ = get_distance_between_coords_3d 27@ {fromY} 28@ {fromZ} 29@ {toX} 0.0 {toY} 0.0 {toZ} 0.0
if 
  31@ > 0.001
goto_if_false @DRONEOP_36005
div_float_lvar_by_float_lvar 27@ /= 31@
div_float_lvar_by_float_lvar 28@ /= 31@
div_float_lvar_by_float_lvar 29@ /= 31@

:DRONEOP_35488
set_lvar_int_to_lvar_int 3@ = 8@
3@ += 16
write_memory 3@ {size} 4 {value} 27@ {vp} False
3@ += 4
write_memory 3@ {size} 4 {value} 28@ {vp} False
3@ += 4
write_memory 3@ {size} 4 {value} 29@ {vp} False
set_lvar_float_to_lvar_float 19@ = 28@
set_lvar_float_to_lvar_float 20@ = 27@
20@ *= -1.0
31@ = get_distance_between_coords_2d 0.0 {fromY} 0.0 {toX} 19@ {toZ} 20@
if 
  31@ > 0.001
goto_if_false @DRONEOP_35644
div_float_lvar_by_float_lvar 19@ /= 31@
div_float_lvar_by_float_lvar 20@ /= 31@
goto @DRONEOP_35664

:DRONEOP_35644
19@ = 1.0
20@ = 0.0

:DRONEOP_35664
set_lvar_int_to_lvar_int 3@ = 8@
write_memory 3@ {size} 4 {value} 19@ {vp} False
3@ += 4
write_memory 3@ {size} 4 {value} 20@ {vp} False
3@ += 4
write_memory 3@ {size} 4 {value} 0 {vp} False
set_lvar_int_to_lvar_int 3@ = 8@
3@ += 32
set_lvar_float_to_lvar_float 31@ = 20@
mult_float_lvar_by_float_lvar 31@ *= 29@
write_memory 3@ {size} 4 {value} 31@ {vp} False
3@ += 4
set_lvar_float_to_lvar_float 31@ = 19@
mult_float_lvar_by_float_lvar 31@ *= 29@
31@ *= -1.0
write_memory 3@ {size} 4 {value} 31@ {vp} False
3@ += 4
set_lvar_float_to_lvar_float 31@ = 19@
mult_float_lvar_by_float_lvar 31@ *= 28@
set_lvar_float_to_lvar_float 30@ = 20@
mult_float_lvar_by_float_lvar 30@ *= 27@
sub_float_lvar_from_float_lvar 31@ -= 30@
write_memory 3@ {size} 4 {value} 31@ {vp} False
set_lvar_int_to_lvar_int 22@ = 26@
22@ *= 4
21@ = 768
add_int_lvar_to_int_lvar 21@ += 22@
gosub @DRONEOP_494
19@ /= 50.0
mult_float_lvar_by_float_lvar 27@ *= 19@
mult_float_lvar_by_float_lvar 28@ *= 19@
mult_float_lvar_by_float_lvar 29@ *= 19@
set_lvar_int_to_lvar_int 3@ = 9@
3@ += 68
write_memory 3@ {size} 4 {value} 27@ {vp} False
3@ += 4
write_memory 3@ {size} 4 {value} 28@ {vp} False
3@ += 4
write_memory 3@ {size} 4 {value} 29@ {vp} False

:DRONEOP_36005
return 

:DRONEOP_36007
set_lvar_int_to_lvar_int 22@ = 26@
22@ *= 4
21@ = 1728
add_int_lvar_to_int_lvar 21@ += 22@
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
if 
  25@ > 0
goto_if_false @DRONEOP_36302
20@ = 4.0
if 
  26@ == 1
goto_if_false @DRONEOP_36132
21@ = 1748
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
20@ += 4.0

:DRONEOP_36132
23@ = 0

:DRONEOP_36139
if 
  24@ = get_random_car_in_sphere_no_save_recursive 27@ {y} 28@ {z} 29@ {radius} 20@ {findNext} 23@ {skipWrecked} True
goto_if_false @DRONEOP_36302
23@ = 1
if 
  is_int_lvar_equal_to_int_lvar 24@ == 2@
goto_if_false @DRONEOP_36205
goto @DRONEOP_36139

:DRONEOP_36205
21@ = 472
gosub @DRONEOP_464
if 
  is_int_lvar_equal_to_int_lvar 22@ == 24@
goto_if_false @DRONEOP_36246
goto @DRONEOP_36139

:DRONEOP_36246
22@ = get_car_health 24@
sub_int_lvar_from_int_lvar 22@ -= 25@
if 
  1 > 22@
goto_if_false @DRONEOP_36287
22@ = 1

:DRONEOP_36287
set_car_health 24@ {health} 22@
goto @DRONEOP_36139

:DRONEOP_36302
return 

:DRONEOP_36304
22@ = 0
21@ = 900
gosub @DRONEOP_524
22@ = -1
21@ = 924
gosub @DRONEOP_524
return 

:DRONEOP_36350
21@ = 1280
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_36563
24@ = get_game_timer 
21@ = 1348
gosub @DRONEOP_464
if 
  is_int_lvar_greater_than_int_lvar 22@ > 24@
goto_if_false @DRONEOP_36536
21@ = 1352
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_36497
21@ = 1344
gosub @DRONEOP_464
string_format 4@ {format} "PHOTO %d SAVED" {args} 22@ 
return 

:DRONEOP_36497
string_format 4@ {format} "PHOTO NOT SAVED (GALLERY OFF)"
return 

:DRONEOP_36536
string_format 4@ {format} "PHOTO MODE  READY"
return 

:DRONEOP_36563
21@ = 408
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 900
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_36944
21@ = 412
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_36891
24@ = get_game_timer 
21@ = 896
gosub @DRONEOP_464
sub_int_lvar_from_int_lvar 22@ -= 24@
if 
  22@ > 0
goto_if_false @DRONEOP_36736
22@ += 999
22@ /= 1000
string_format 4@ {format} "RELOAD %d" {args} 22@ 
return 

:DRONEOP_36736
if 
  26@ == 1
goto_if_false @DRONEOP_36876
21@ = 936
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_36809
string_format 4@ {format} "LOCKED  FIRE"
return 

:DRONEOP_36809
21@ = 928
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_36859
string_format 4@ {format} "LOCKING"
return 

:DRONEOP_36859
string_format 4@ {format} "NO LOCK"
return 

:DRONEOP_36876
string_format 4@ {format} "READY"
return 

:DRONEOP_36891
21@ = 1776
gosub @DRONEOP_27800
string_format 4@ {format} "EMPTY   %c RETURN TO BASE" {args} 22@ 
return 

:DRONEOP_36944
21@ = 940
gosub @DRONEOP_494
cset_lvar_int_to_lvar_float 22@ =# 19@
22@ += 1
if 
  26@ == 1
goto_if_false @DRONEOP_37018
string_format 4@ {format} "TRACK  TOF %d" {args} 22@ 
return 

:DRONEOP_37018
string_format 4@ {format} "LASE  TOF %d" {args} 22@ 
return 

:DRONEOP_37043
21@ = 408
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_37486
21@ = 928
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 22@
if 
  24@ > 0
goto_if_false @DRONEOP_37486
if 
  does_vehicle_exist 24@
goto_if_false @DRONEOP_37486
27@, 28@, 29@ = get_car_coordinates 24@
gosub @DRONEOP_28914
if 
  22@ == 1
goto_if_false @DRONEOP_37486
set_lvar_float_to_lvar_float 19@ = 27@
21@ = 1008
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 28@
21@ = 1012
gosub @DRONEOP_554
21@ = 936
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 10@ = 22@
if 
  10@ == 1
goto_if_false @DRONEOP_37266
goto @DRONEOP_37320

:DRONEOP_37266
24@ = get_game_timer 
24@ /= 150
set_lvar_int_to_lvar_int 25@ = 24@
25@ /= 2
25@ *= 2
if 
  is_int_lvar_equal_to_int_lvar 24@ == 25@
goto_if_false @DRONEOP_37486

:DRONEOP_37320
9@ = 12
gosub @DRONEOP_37488
if 
  10@ == 1
goto_if_false @DRONEOP_37486
9@ = 9
gosub @DRONEOP_37488
string_format 4@ {format} "LOCK"
add_text_label 'DRN23' {text} 4@
21@ = 1008
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
21@ = 1012
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 28@ = 19@
28@ += 16.0
8@ = 1
9@ = 0
gosub @DRONEOP_21761
display_text 27@ {offsetTop} 28@ {key} 'DRN23'

:DRONEOP_37486
return 

:DRONEOP_37488
cset_lvar_float_to_lvar_int 19@ =# 9@
21@ = 1016
gosub @DRONEOP_554
21@ = 1016
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 29@ = 19@
29@ *= 2.0
30@ = 1.0
21@ = 1012
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 28@ = 19@
21@ = 1016
gosub @DRONEOP_494
sub_float_lvar_from_float_lvar 28@ -= 19@
21@ = 1008
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
gosub @DRONEOP_21318
21@ = 1012
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 28@ = 19@
21@ = 1016
gosub @DRONEOP_494
add_float_lvar_to_float_lvar 28@ += 19@
gosub @DRONEOP_21318
21@ = 1012
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 28@ = 19@
29@ = 0.8
21@ = 1016
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 30@ = 19@
30@ *= 2.0
21@ = 1008
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
21@ = 1016
gosub @DRONEOP_494
sub_float_lvar_from_float_lvar 27@ -= 19@
gosub @DRONEOP_21318
21@ = 1008
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
21@ = 1016
gosub @DRONEOP_494
add_float_lvar_to_float_lvar 27@ += 19@
gosub @DRONEOP_21318
return 

:DRONEOP_37857
hex
 00(2048)
end

:DRONEOP_39905
hex
 00(128)
end
