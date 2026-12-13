{$CLEO .cs}
Alloc($PLAYER_ACTOR, 3)
Alloc($PLAYER_CHAR, 2)

script_name 'DRONEOP'
0@ = get_label_pointer @DRONEOP_38163
4@ = get_label_pointer @DRONEOP_40211
1@ = 0
2@ = -1
gosub @DRONEOP_785

:DRONEOP_52
wait 250
if 
  is_player_playing $PLAYER_CHAR
goto_if_false @DRONEOP_52
gosub @DRONEOP_10772

:DRONEOP_80
wait 0
gosub @DRONEOP_16312
if 
  22@ == 0
goto_if_false @DRONEOP_113
wait 50

:DRONEOP_113
if 
  is_player_playing $PLAYER_CHAR
goto_if_false @DRONEOP_450
gosub @DRONEOP_10921
21@ = 0
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_450
21@ = 12
gosub @DRONEOP_584
set_lvar_int_to_lvar_int 26@ = 22@
gosub @DRONEOP_11157
if 
  22@ == 1
goto_if_false @DRONEOP_428
gosub @DRONEOP_19500
if 
  22@ == 1
goto_if_false @DRONEOP_428
21@ = 436
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_80
gosub @DRONEOP_11561
if 
  26@ == 1
goto_if_false @DRONEOP_80
gosub @DRONEOP_15863
if 
  22@ == 0
goto_if_false @DRONEOP_80
gosub @DRONEOP_11918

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
gosub @DRONEOP_14153
if 
  22@ == 1
goto_if_false @DRONEOP_330

:DRONEOP_414
gosub @DRONEOP_13396
goto @DRONEOP_80

:DRONEOP_428
22@ = 0
21@ = 436
gosub @DRONEOP_524

:DRONEOP_450
gosub @DRONEOP_11852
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
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "OpenDoors"
goto_if_false @DRONEOP_1202
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_1202
21@ = 96
gosub @DRONEOP_524
19@ = 1.2
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "PromptRadius"
goto_if_false @DRONEOP_1293
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1293
21@ = 196
gosub @DRONEOP_554
22@ = 100
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FrontChance"
goto_if_false @DRONEOP_1381
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_1381
21@ = 212
gosub @DRONEOP_524
22@ = 700
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "DoorTime"
goto_if_false @DRONEOP_1467
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_1467
21@ = 216
gosub @DRONEOP_524
19@ = 60.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "StartAltitude"
goto_if_false @DRONEOP_1562
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1562
21@ = 128
gosub @DRONEOP_554
19@ = 60.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MinAltitude"
goto_if_false @DRONEOP_1655
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1655
21@ = 132
gosub @DRONEOP_554
19@ = 600.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MaxAltitude"
goto_if_false @DRONEOP_1748
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1748
21@ = 136
gosub @DRONEOP_554
19@ = 15.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "AltitudeRate"
goto_if_false @DRONEOP_1842
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1842
21@ = 164
gosub @DRONEOP_554
19@ = 150.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "StartRadius"
goto_if_false @DRONEOP_1935
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_1935
21@ = 140
gosub @DRONEOP_554
19@ = 80.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MinRadius"
goto_if_false @DRONEOP_2026
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2026
21@ = 144
gosub @DRONEOP_554
19@ = 400.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MaxRadius"
goto_if_false @DRONEOP_2117
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2117
21@ = 148
gosub @DRONEOP_554
19@ = 30.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "RadiusRate"
goto_if_false @DRONEOP_2209
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2209
21@ = 168
gosub @DRONEOP_554
19@ = 27.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "StartSpeed"
goto_if_false @DRONEOP_2301
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2301
21@ = 152
gosub @DRONEOP_554
19@ = 16.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MinSpeed"
goto_if_false @DRONEOP_2391
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2391
21@ = 156
gosub @DRONEOP_554
19@ = 60.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MaxSpeed"
goto_if_false @DRONEOP_2481
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2481
21@ = 160
gosub @DRONEOP_554
19@ = 5.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "SpeedRate"
goto_if_false @DRONEOP_2572
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2572
21@ = 172
gosub @DRONEOP_554
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "Clockwise"
goto_if_false @DRONEOP_2660
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_2660
21@ = 64
gosub @DRONEOP_524
19@ = 25.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Drone" {key} "MinClearance"
goto_if_false @DRONEOP_2753
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2753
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
goto_if_false @DRONEOP_2943
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_2943
21@ = 176
gosub @DRONEOP_554
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "InvertY"
goto_if_false @DRONEOP_3030
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3030
21@ = 68
gosub @DRONEOP_524
19@ = 70.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "BaseFOV"
goto_if_false @DRONEOP_3119
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_3119
21@ = 180
gosub @DRONEOP_554
19@ = 1500.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "MaxRange"
goto_if_false @DRONEOP_3210
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_3210
21@ = 184
gosub @DRONEOP_554
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "StartVision"
goto_if_false @DRONEOP_3301
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3301
21@ = 104
gosub @DRONEOP_524
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "ZoomStyle"
goto_if_false @DRONEOP_3389
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3389
21@ = 108
gosub @DRONEOP_524
22@ = 250
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "ZoomCooldown"
goto_if_false @DRONEOP_3481
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3481
21@ = 112
gosub @DRONEOP_524
22@ = 80
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "ZoomStepTime"
goto_if_false @DRONEOP_3572
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3572
21@ = 244
gosub @DRONEOP_524
22@ = 83
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "AltitudeDown"
goto_if_false @DRONEOP_3662
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3662
21@ = 16
gosub @DRONEOP_524
22@ = 87
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "AltitudeUp"
goto_if_false @DRONEOP_3749
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3749
21@ = 20
gosub @DRONEOP_524
22@ = 65
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "RadiusIn"
goto_if_false @DRONEOP_3834
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3834
21@ = 24
gosub @DRONEOP_524
22@ = 68
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "RadiusOut"
goto_if_false @DRONEOP_3920
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_3920
21@ = 28
gosub @DRONEOP_524
22@ = 81
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Slower"
goto_if_false @DRONEOP_4003
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4003
21@ = 32
gosub @DRONEOP_524
22@ = 69
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Faster"
goto_if_false @DRONEOP_4086
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4086
21@ = 36
gosub @DRONEOP_524
22@ = 107
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "ZoomIn"
goto_if_false @DRONEOP_4169
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4169
21@ = 40
gosub @DRONEOP_524
22@ = 109
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "ZoomOut"
goto_if_false @DRONEOP_4253
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4253
21@ = 44
gosub @DRONEOP_524
22@ = 78
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Vision"
goto_if_false @DRONEOP_4336
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4336
21@ = 48
gosub @DRONEOP_524
22@ = 82
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Recenter"
goto_if_false @DRONEOP_4421
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4421
21@ = 52
gosub @DRONEOP_524
22@ = 70
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Exit"
goto_if_false @DRONEOP_4502
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4502
21@ = 56
gosub @DRONEOP_524
22@ = 72
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Help"
goto_if_false @DRONEOP_4583
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4583
21@ = 228
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Fire"
goto_if_false @DRONEOP_4665
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4665
21@ = 252
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Units"
goto_if_false @DRONEOP_4747
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4747
21@ = 60
gosub @DRONEOP_524
22@ = 60
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Red"
goto_if_false @DRONEOP_4826
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4826
21@ = 72
gosub @DRONEOP_524
22@ = 255
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Green"
goto_if_false @DRONEOP_4908
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4908
21@ = 76
gosub @DRONEOP_524
22@ = 110
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Blue"
goto_if_false @DRONEOP_4988
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_4988
21@ = 80
gosub @DRONEOP_524
22@ = 255
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Alpha"
goto_if_false @DRONEOP_5070
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_5070
21@ = 84
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Font"
goto_if_false @DRONEOP_5150
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_5150
21@ = 88
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Outline"
goto_if_false @DRONEOP_5233
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_5233
21@ = 92
gosub @DRONEOP_524
19@ = 0.24
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "TextWidth"
goto_if_false @DRONEOP_5321
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_5321
21@ = 188
gosub @DRONEOP_554
19@ = 1.1
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "TextHeight"
goto_if_false @DRONEOP_5411
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_5411
21@ = 192
gosub @DRONEOP_554
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "ShowHelp"
goto_if_false @DRONEOP_5496
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_5496
21@ = 100
gosub @DRONEOP_524
22@ = 10000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "HelpTime"
goto_if_false @DRONEOP_5581
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_5581
21@ = 232
gosub @DRONEOP_524
19@ = 0.3
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "HelpWidth"
goto_if_false @DRONEOP_5670
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_5670
21@ = 236
gosub @DRONEOP_554
19@ = 1.3
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "HelpHeight"
goto_if_false @DRONEOP_5760
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_5760
21@ = 240
gosub @DRONEOP_554
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "Glow"
goto_if_false @DRONEOP_5841
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_5841
21@ = 116
gosub @DRONEOP_524
19@ = 1.2
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "GlowSize"
goto_if_false @DRONEOP_5928
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_5928
21@ = 220
gosub @DRONEOP_554
22@ = 45
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "GlowAlpha"
goto_if_false @DRONEOP_6014
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6014
21@ = 120
gosub @DRONEOP_524
22@ = 2
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "GlowText"
goto_if_false @DRONEOP_6098
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6098
21@ = 124
gosub @DRONEOP_524
19@ = 120.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "HellfireSpeed"
goto_if_false @DRONEOP_6194
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_6194
21@ = 768
gosub @DRONEOP_554
19@ = 180.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerSpeed"
goto_if_false @DRONEOP_6290
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_6290
21@ = 772
gosub @DRONEOP_554
19@ = 140.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "GriffinSpeed"
goto_if_false @DRONEOP_6386
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_6386
21@ = 776
gosub @DRONEOP_554
22@ = 6000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "HellfireReload"
goto_if_false @DRONEOP_6482
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6482
21@ = 784
gosub @DRONEOP_524
22@ = 4000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerReload"
goto_if_false @DRONEOP_6577
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6577
21@ = 788
gosub @DRONEOP_524
22@ = 3000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "GriffinReload"
goto_if_false @DRONEOP_6672
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6672
21@ = 792
gosub @DRONEOP_524
22@ = 7
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "HellfireBlast"
goto_if_false @DRONEOP_6766
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6766
21@ = 800
gosub @DRONEOP_524
22@ = -1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerBlast"
goto_if_false @DRONEOP_6859
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6859
21@ = 804
gosub @DRONEOP_524
22@ = -1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "GriffinBlast"
goto_if_false @DRONEOP_6952
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_6952
21@ = 808
gosub @DRONEOP_524
19@ = 4.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "TurnRate"
goto_if_false @DRONEOP_7044
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_7044
21@ = 860
gosub @DRONEOP_554
22@ = 1500
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "LockTime"
goto_if_false @DRONEOP_7134
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7134
21@ = 832
gosub @DRONEOP_524
19@ = 45.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "LockArea"
goto_if_false @DRONEOP_7226
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_7226
21@ = 836
gosub @DRONEOP_554
19@ = 800.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "LockRange"
goto_if_false @DRONEOP_7319
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_7319
21@ = 840
gosub @DRONEOP_554
22@ = 2
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Mode"
goto_if_false @DRONEOP_7401
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7401
21@ = 852
gosub @DRONEOP_524
19@ = 0.5
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Camera" {key} "MouseSmooth"
goto_if_false @DRONEOP_7495
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_7495
21@ = 856
gosub @DRONEOP_554
22@ = 1500
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "AlertTime"
goto_if_false @DRONEOP_7582
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7582
21@ = 864
gosub @DRONEOP_524
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "StartMode"
goto_if_false @DRONEOP_7668
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7668
21@ = 868
gosub @DRONEOP_524
22@ = 255
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "AlertRed"
goto_if_false @DRONEOP_7754
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7754
21@ = 872
gosub @DRONEOP_524
22@ = 40
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "AlertGreen"
goto_if_false @DRONEOP_7841
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7841
21@ = 876
gosub @DRONEOP_524
22@ = 40
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "HUD" {key} "AlertBlue"
goto_if_false @DRONEOP_7927
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_7927
21@ = 880
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "VanProof"
goto_if_false @DRONEOP_8012
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8012
21@ = 1772
gosub @DRONEOP_524
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "PoliceIgnore"
goto_if_false @DRONEOP_8101
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8101
21@ = 1780
gosub @DRONEOP_524
19@ = 40.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "CopRadius"
goto_if_false @DRONEOP_8190
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_8190
21@ = 1752
gosub @DRONEOP_554
19@ = 100.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "HeliRadius"
goto_if_false @DRONEOP_8280
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_8280
21@ = 1800
gosub @DRONEOP_554
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "RefuseIfSeen"
goto_if_false @DRONEOP_8369
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8369
21@ = 1716
gosub @DRONEOP_524
19@ = 40.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "SeenDistance"
goto_if_false @DRONEOP_8461
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_8461
21@ = 1756
gosub @DRONEOP_554
22@ = 255
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FoundRed"
goto_if_false @DRONEOP_8547
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8547
21@ = 1696
gosub @DRONEOP_524
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FoundGreen"
goto_if_false @DRONEOP_8634
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8634
21@ = 1700
gosub @DRONEOP_524
22@ = 77
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FoundBlue"
goto_if_false @DRONEOP_8720
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8720
21@ = 1704
gosub @DRONEOP_524
22@ = 60
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FoundSize"
goto_if_false @DRONEOP_8806
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8806
21@ = 1708
gosub @DRONEOP_524
22@ = 4000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Van" {key} "FoundTime"
goto_if_false @DRONEOP_8893
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8893
21@ = 1712
gosub @DRONEOP_524
22@ = 2
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "HellfireAmmo"
goto_if_false @DRONEOP_8986
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_8986
21@ = 1760
gosub @DRONEOP_524
22@ = 4
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerAmmo"
goto_if_false @DRONEOP_9078
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9078
21@ = 1764
gosub @DRONEOP_524
22@ = 6
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "GriffinAmmo"
goto_if_false @DRONEOP_9170
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9170
21@ = 1768
gosub @DRONEOP_524
22@ = 66
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Keys" {key} "Rearm"
goto_if_false @DRONEOP_9253
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9253
21@ = 1776
gosub @DRONEOP_524
22@ = 2
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "RearmTime"
goto_if_false @DRONEOP_9343
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9343
21@ = 1784
gosub @DRONEOP_524
22@ = 400
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "RearmSpeed"
goto_if_false @DRONEOP_9435
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9435
21@ = 1788
gosub @DRONEOP_524
22@ = 0
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "HellfireDamage"
goto_if_false @DRONEOP_9530
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9530
21@ = 1728
gosub @DRONEOP_524
22@ = 750
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerDamage"
goto_if_false @DRONEOP_9625
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9625
21@ = 1732
gosub @DRONEOP_524
22@ = 450
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "GriffinDamage"
goto_if_false @DRONEOP_9720
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_9720
21@ = 1736
gosub @DRONEOP_524
19@ = 10.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerTurnRate"
goto_if_false @DRONEOP_9819
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_9819
21@ = 1744
gosub @DRONEOP_554
19@ = 8.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Weapons" {key} "StingerFuse"
goto_if_false @DRONEOP_9914
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_9914
21@ = 1748
gosub @DRONEOP_554
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Reports" {key} "Reports"
goto_if_false @DRONEOP_10002
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_10002
21@ = 1720
gosub @DRONEOP_524
22@ = 35
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Reports" {key} "ReportChance"
goto_if_false @DRONEOP_10095
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_10095
21@ = 1724
gosub @DRONEOP_524
19@ = 50.0
if 
  20@ = read_float_from_ini_file "cleo\DroneOperator.ini" {section} "Reports" {key} "WitnessRadius"
goto_if_false @DRONEOP_10192
set_lvar_float_to_lvar_float 19@ = 20@

:DRONEOP_10192
21@ = 1740
gosub @DRONEOP_554
22@ = 10000
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Reports" {key} "ReportDelay"
goto_if_false @DRONEOP_10285
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_10285
21@ = 1792
gosub @DRONEOP_524
22@ = 2
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Reports" {key} "ReportStars"
goto_if_false @DRONEOP_10377
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_10377
21@ = 1796
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Photo" {key} "SaveToGallery"
goto_if_false @DRONEOP_10469
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_10469
21@ = 884
gosub @DRONEOP_524
22@ = 1
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Photo" {key} "Shutter"
goto_if_false @DRONEOP_10555
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_10555
21@ = 888
gosub @DRONEOP_524
22@ = 800
if 
  23@ = read_int_from_ini_file "cleo\DroneOperator.ini" {section} "Photo" {key} "PhotoDelay"
goto_if_false @DRONEOP_10645
set_lvar_int_to_lvar_int 22@ = 23@

:DRONEOP_10645
21@ = 892
gosub @DRONEOP_524
21@ = 60
gosub @DRONEOP_464
19@ = 1.0
20@ = 3.6
if 
  22@ == 1
goto_if_false @DRONEOP_10732
19@ = 3.2808
20@ = 1.9438

:DRONEOP_10732
21@ = 448
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 20@
21@ = 452
gosub @DRONEOP_554
return 

:DRONEOP_10772
21@ = 4
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_10919
21@ = 0
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_10874
print_string_now "~y~DRONE OPERATOR 1.0.0~w~ on" {time} 2500
return 

:DRONEOP_10874
print_string_now "~y~DRONE OPERATOR 1.0.0~w~ off (AZ5=0)" {time} 2500

:DRONEOP_10919
return 

:DRONEOP_10921
21@ = 8
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_11148
gosub @DRONEOP_11852
gosub @DRONEOP_785
21@ = 4
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_11139
21@ = 0
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_11084
print_string_now "~y~DRONE OPERATOR 1.0.0~w~ reloaded: on" {time} 2500
goto @DRONEOP_11139

:DRONEOP_11084
print_string_now "~y~DRONE OPERATOR 1.0.0~w~ reloaded: off (AZ5=0)" {time} 2500

:DRONEOP_11139
22@ = 1
return 

:DRONEOP_11148
22@ = 0
return 

:DRONEOP_11157
if 
  is_char_on_foot $PLAYER_ACTOR
goto_if_false @DRONEOP_11552
27@, 28@, 29@ = get_char_coordinates $PLAYER_ACTOR
23@ = 0

:DRONEOP_11194
if 
  24@ = get_random_car_in_sphere_no_save_recursive 27@ {y} 28@ {z} 29@ {radius} 12.0 {findNext} 23@ {skipWrecked} True
goto_if_false @DRONEOP_11552
23@ = 1
25@ = get_car_model 24@
if 
  25@ == 582
goto_if_false @DRONEOP_11194
22@ = get_driver_of_car 24@
if 
  22@ == -1
goto_if_false @DRONEOP_11194
30@ = get_car_speed 24@
if 
  1.0 > 30@
goto_if_false @DRONEOP_11194
21@ = 428
gosub @DRONEOP_494
if 
  19@ == 0.0
goto_if_false @DRONEOP_11410
30@, 20@, 31@, 19@, 19@, 19@ = get_model_dimensions 25@
20@ -= 0.6
set_lvar_float_to_lvar_float 19@ = 20@
21@ = 428
gosub @DRONEOP_554

:DRONEOP_11410
set_lvar_float_to_lvar_float 20@ = 19@
30@, 31@, 19@ = get_offset_from_car_in_world_coords 24@ {xOffset} 0.0 {yOffset} 20@ {zOffset} 0.0
sub_float_lvar_from_float_lvar 19@ -= 29@
if and
  2.0 > 19@
  19@ > -2.0
goto_if_false @DRONEOP_11194
20@ = get_distance_between_coords_2d 27@ {fromY} 28@ {toX} 30@ {toZ} 31@
21@ = 196
gosub @DRONEOP_494
if 
  is_float_lvar_greater_than_float_lvar 19@ > 20@
goto_if_false @DRONEOP_11194
set_lvar_int_to_lvar_int 2@ = 24@
22@ = 1
return 

:DRONEOP_11552
22@ = 0
return 

:DRONEOP_11561
21@ = 432
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_11850
21@ = 12
gosub @DRONEOP_464
if or
  22@ < 48
  22@ > 90
goto_if_false @DRONEOP_11719
string_format 4@ {format} "Press the drone key to climb into the back and operate the ~y~drone~w~."
goto @DRONEOP_11796

:DRONEOP_11719
string_format 4@ {format} "Press ~y~%c~w~ to climb into the back and operate the ~y~drone~w~." {args} 22@ 

:DRONEOP_11796
add_text_label 'DRNHLP' {text} 4@
print_help 'DRNHLP'
set_player_enter_car_button $PLAYER_CHAR {enabled} False
22@ = 1
21@ = 432
gosub @DRONEOP_524

:DRONEOP_11850
return 

:DRONEOP_11852
21@ = 432
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_11916
clear_help 
set_player_enter_car_button $PLAYER_CHAR {enabled} True
22@ = 0
21@ = 432
gosub @DRONEOP_524

:DRONEOP_11916
return 

:DRONEOP_11918
gosub @DRONEOP_11852
gosub @DRONEOP_14793
21@ = 96
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_11983
9@ = 1
gosub @DRONEOP_19849
wait 150

:DRONEOP_11983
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
goto_if_false @DRONEOP_12085
set_everyone_ignore_player $PLAYER_CHAR {state} True
22@ = 1
gosub @DRONEOP_14874

:DRONEOP_12085
freeze_car_position 2@ {state} True
21@ = 1772
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_12140
set_car_proofs 2@ {bulletProof} True {fireProof} True {explosionProof} True {collisionProof} True {meleeProof} True

:DRONEOP_12140
if 
  does_vehicle_exist 2@
goto_if_false @DRONEOP_12208
control_car_door 2@ {door} CarDoor.LeftRearDoor {state} CarDoorState.Intact {angle} 0.0
control_car_door 2@ {door} CarDoor.RightRearDoor {state} CarDoorState.Intact {angle} 0.0
open_car_door_a_bit 2@ {door} CarDoor.LeftRearDoor {value} 0.0
open_car_door_a_bit 2@ {door} CarDoor.RightRearDoor {value} 0.0

:DRONEOP_12208
display_hud False
display_radar False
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
goto_if_false @DRONEOP_12450
goto @DRONEOP_12566

:DRONEOP_12450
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
goto_if_false @DRONEOP_12544
goto @DRONEOP_12551

:DRONEOP_12544
22@ = 1

:DRONEOP_12551
21@ = 412
gosub @DRONEOP_524

:DRONEOP_12566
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
goto_if_false @DRONEOP_12757
goto @DRONEOP_12764

:DRONEOP_12757
22@ = 0

:DRONEOP_12764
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
goto_if_false @DRONEOP_13121
goto @DRONEOP_13128

:DRONEOP_13121
22@ = 0

:DRONEOP_13128
21@ = 404
gosub @DRONEOP_524
gosub @DRONEOP_19391
22@ = 0
21@ = 496
gosub @DRONEOP_524
22@ = 1
21@ = 460
gosub @DRONEOP_524
18@ = 0.0
gosub @DRONEOP_17000
camera_persist_fov True
21@ = 180
gosub @DRONEOP_494
camera_set_lerp_fov 19@ {to} 19@ {time} 100 {ease} True
set_fixed_camera_position 12@ {y} 13@ {z} 14@ {upVecOffsetX} 0.0 {upVecOffsetY} 0.0 {upVecOffsetZ} 0.0
point_camera_at_point 15@ {y} 16@ {z} 17@ {switchStyle} SwitchType.JumpCut
gosub @DRONEOP_20498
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
goto_if_false @DRONEOP_13387
gosub @DRONEOP_28028

:DRONEOP_13387
1@ = 1
return 

:DRONEOP_13396
do_fade 400 {direction} Fade.Out
wait 450
gosub @DRONEOP_21510
gosub @DRONEOP_36610
gosub @DRONEOP_32136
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
goto_if_false @DRONEOP_13737
if 
  is_car_dead 2@
goto_if_false @DRONEOP_13554
goto @DRONEOP_13737

:DRONEOP_13554
26@ = 1
freeze_car_position 2@ {state} False
21@ = 1772
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_13616
set_car_proofs 2@ {bulletProof} False {fireProof} False {explosionProof} False {collisionProof} False {meleeProof} False

:DRONEOP_13616
21@ = 428
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
27@, 28@, 29@ = get_offset_from_car_in_world_coords 2@ {xOffset} 0.0 {yOffset} 20@ {zOffset} 0.0
set_char_coordinates $PLAYER_ACTOR {x} 27@ {y} 28@ {z} 29@
30@ = get_car_heading 2@
30@ += 180.0
if 
  30@ >= 360.0
goto_if_false @DRONEOP_13729
30@ -= 360.0

:DRONEOP_13729
set_char_heading $PLAYER_ACTOR {heading} 30@

:DRONEOP_13737
set_char_visible $PLAYER_ACTOR {state} True
set_char_collision $PLAYER_ACTOR {state} True
freeze_char_position $PLAYER_ACTOR {state} False
set_char_proofs $PLAYER_ACTOR {bulletProof} False {fireProof} False {explosionProof} False {collisionProof} False {meleeProof} False
21@ = 1780
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_13813
set_everyone_ignore_player $PLAYER_CHAR {state} False

:DRONEOP_13813
22@ = 0
gosub @DRONEOP_14874
set_camera_behind_player 
restore_camera_jumpcut 
if 
  26@ == 1
goto_if_false @DRONEOP_13905
21@ = 96
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_13905
open_car_door_a_bit 2@ {door} CarDoor.LeftRearDoor {value} 1.0
open_car_door_a_bit 2@ {door} CarDoor.RightRearDoor {value} 1.0

:DRONEOP_13905
wait 100
21@ = 1380
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_14021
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

:DRONEOP_14021
do_fade 500 {direction} Fade.In
8@ = get_game_timer 

:DRONEOP_14033
wait 0
gosub @DRONEOP_16312
22@ = get_game_timer 
sub_int_lvar_from_int_lvar 22@ -= 8@
if 
  600 > 22@
goto_if_false @DRONEOP_14083
goto @DRONEOP_14033

:DRONEOP_14083
if 
  26@ == 1
goto_if_false @DRONEOP_14115
9@ = 0
gosub @DRONEOP_19849

:DRONEOP_14115
gosub @DRONEOP_14833
22@ = 1
21@ = 436
gosub @DRONEOP_524
1@ = 0
return 

:DRONEOP_14153
18@ = read_memory 12045148 {size} 4 {vp} False
18@ /= 50.0
gosub @DRONEOP_10921
if 
  22@ == 1
goto_if_false @DRONEOP_14216
gosub @DRONEOP_21510
gosub @DRONEOP_20498

:DRONEOP_14216
21@ = 228
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_14310
21@ = 496
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_14296
gosub @DRONEOP_28028
goto @DRONEOP_14310

:DRONEOP_14296
22@ = 0
gosub @DRONEOP_524

:DRONEOP_14310
24@ = 16
25@ = 384
26@ = 164
10@ = 132
gosub @DRONEOP_16741
24@ = 24
25@ = 388
26@ = 168
10@ = 144
gosub @DRONEOP_16741
24@ = 32
25@ = 392
26@ = 172
10@ = 156
gosub @DRONEOP_16741
gosub @DRONEOP_17000
gosub @DRONEOP_20657
gosub @DRONEOP_17530
gosub @DRONEOP_18540
gosub @DRONEOP_24516
gosub @DRONEOP_29584
gosub @DRONEOP_30301
gosub @DRONEOP_32426
gosub @DRONEOP_33807
gosub @DRONEOP_32018
21@ = 48
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_14587
21@ = 404
gosub @DRONEOP_464
22@ += 1
if 
  22@ > 2
goto_if_false @DRONEOP_14573
22@ = 0

:DRONEOP_14573
gosub @DRONEOP_524
gosub @DRONEOP_19391

:DRONEOP_14587
set_fixed_camera_position 12@ {y} 13@ {z} 14@ {upVecOffsetX} 0.0 {upVecOffsetY} 0.0 {upVecOffsetZ} 0.0
point_camera_at_point 15@ {y} 16@ {z} 17@ {switchStyle} SwitchType.JumpCut
gosub @DRONEOP_22548
gosub @DRONEOP_15370
gosub @DRONEOP_14998
if 
  22@ == 1
goto_if_false @DRONEOP_14696
22@ = 1
21@ = 1380
gosub @DRONEOP_524
22@ = 1
return 

:DRONEOP_14696
21@ = 56
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_14784
21@ = 440
gosub @DRONEOP_464
23@ = get_game_timer 
sub_int_lvar_from_int_lvar 23@ -= 22@
if 
  23@ > 1000
goto_if_false @DRONEOP_14784
22@ = 1
return 

:DRONEOP_14784
22@ = 0
return 

:DRONEOP_14793
22@ = read_memory 12006758 {size} 1 {vp} False
22@ = 32 | 22@
write_memory 12006758 {size} 1 {value} 22@ {vp} False
return 

:DRONEOP_14833
22@ = read_memory 12006758 {size} 1 {vp} False
22@ = 223 & 22@
write_memory 12006758 {size} 1 {value} 22@ {vp} False
return 

:DRONEOP_14874
set_lvar_int_to_lvar_int 24@ = 22@
call_function_return 5694000 {numArgs} 1 {pop} 1 {args} -1 {var_funcRet} 22@ 
if 
  22@ == 0
goto_if_false @DRONEOP_14919
return 

:DRONEOP_14919
22@ += 30
23@ = read_memory 22@ {size} 1 {vp} False
if 
  24@ == 1
goto_if_false @DRONEOP_14973
23@ = 4 | 23@
goto @DRONEOP_14984

:DRONEOP_14973
23@ = 251 & 23@

:DRONEOP_14984
write_memory 22@ {size} 1 {value} 23@ {vp} False
return 

:DRONEOP_14998
21@ = 1780
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_15361
if 
  is_wanted_level_greater $PLAYER_CHAR {wantedLevel} 0
goto_if_false @DRONEOP_15361
24@ = get_game_timer 
21@ = 1372
gosub @DRONEOP_464
if 
  is_int_lvar_greater_or_equal_to_int_lvar 24@ >= 22@
goto_if_false @DRONEOP_15361
set_lvar_int_to_lvar_int 22@ = 24@
22@ += 250
gosub @DRONEOP_524
27@, 28@, 29@ = get_car_coordinates 2@
29@ += 1.0
21@ = 1752
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
21@ = 0
gosub @DRONEOP_16076
if 
  22@ == 0
goto_if_false @DRONEOP_15352
21@ = 1800
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
23@ = 0

:DRONEOP_15220
if 
  24@ = get_random_car_in_sphere_no_save_recursive 27@ {y} 28@ {z} 29@ {radius} 20@ {findNext} 23@ {skipWrecked} True
goto_if_false @DRONEOP_15361
23@ = 1
25@ = get_car_model 24@
if 
  25@ == 497
goto_if_false @DRONEOP_15220
30@, 31@, 19@ = get_car_coordinates 24@
19@ -= 1.5
if 
  is_line_of_sight_clear 30@ {fromY} 31@ {fromZ} 19@ {toX} 27@ {toY} 28@ {toZ} 29@ {buildings} True {cars} False {chars} False {objects} True {particles} False
goto_if_false @DRONEOP_15220

:DRONEOP_15352
22@ = 1
return 

:DRONEOP_15361
22@ = 0
return 

:DRONEOP_15370
21@ = 1720
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_15861
21@ = 1392
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_15567
21@ = 1396
gosub @DRONEOP_464
23@ = get_game_timer 
if 
  is_int_lvar_greater_or_equal_to_int_lvar 23@ >= 22@
goto_if_false @DRONEOP_15861
22@ = 2
21@ = 1392
gosub @DRONEOP_524
if 
  is_wanted_level_greater $PLAYER_CHAR {wantedLevel} 0
goto_if_false @DRONEOP_15517
return 

:DRONEOP_15517
21@ = 1796
gosub @DRONEOP_464
if and
  22@ >= 1
  22@ <= 6
goto_if_false @DRONEOP_15565
alter_wanted_level_no_drop $PLAYER_CHAR {wantedLevel} 22@

:DRONEOP_15565
return 

:DRONEOP_15567
if 
  22@ == 0
goto_if_false @DRONEOP_15861
21@ = 1388
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_15861
22@ = 0
gosub @DRONEOP_524
if 
  is_wanted_level_greater $PLAYER_CHAR {wantedLevel} 0
goto_if_false @DRONEOP_15674
22@ = 2
21@ = 1392
gosub @DRONEOP_524
return 

:DRONEOP_15674
21@ = 1724
gosub @DRONEOP_464
23@ = generate_random_int_in_range 0 {max} 100
if 
  is_int_lvar_greater_than_int_lvar 22@ > 23@
goto_if_false @DRONEOP_15861
27@, 28@, 29@ = get_car_coordinates 2@
29@ += 1.0
21@ = 1740
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
21@ = 1
gosub @DRONEOP_16076
if 
  22@ == 1
goto_if_false @DRONEOP_15861
22@ = 1
21@ = 1392
gosub @DRONEOP_524
21@ = 1792
gosub @DRONEOP_464
23@ = get_game_timer 
add_int_lvar_to_int_lvar 22@ += 23@
21@ = 1396
gosub @DRONEOP_524

:DRONEOP_15861
return 

:DRONEOP_15863
21@ = 1716
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_16067
if 
  is_wanted_level_greater $PLAYER_CHAR {wantedLevel} 0
goto_if_false @DRONEOP_16067
27@, 28@, 29@ = get_char_coordinates $PLAYER_ACTOR
29@ += 0.5
21@ = 1756
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
21@ = 0
gosub @DRONEOP_16076
if 
  22@ == 1
goto_if_false @DRONEOP_16067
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

:DRONEOP_16067
22@ = 0
return 

:DRONEOP_16076
23@ = 0

:DRONEOP_16083
if 
  24@ = get_random_char_in_sphere_no_save_recursive 27@ {y} 28@ {z} 29@ {radius} 20@ {findNext} 23@ {filter} CharSearchFilter.AnyAliveNPC
goto_if_false @DRONEOP_16303
23@ = 1
if 
  not is_char_dead 24@
goto_if_false @DRONEOP_16083
25@ = get_ped_type 24@
if 
  21@ == 1
goto_if_false @DRONEOP_16211
if or
  25@ == 4
  25@ == 5
  25@ == 18
  25@ == 19
goto_if_false @DRONEOP_16083
goto @DRONEOP_16229

:DRONEOP_16211
if 
  25@ == 6
goto_if_false @DRONEOP_16083

:DRONEOP_16229
30@, 31@, 19@ = get_char_coordinates 24@
19@ += 0.6
if 
  is_line_of_sight_clear 30@ {fromY} 31@ {fromZ} 19@ {toX} 27@ {toY} 28@ {toZ} 29@ {buildings} True {cars} False {chars} False {objects} True {particles} False
goto_if_false @DRONEOP_16083
22@ = 1
return 

:DRONEOP_16303
22@ = 0
return 

:DRONEOP_16312
21@ = 1384
gosub @DRONEOP_464
23@ = get_game_timer 
if 
  is_int_lvar_greater_than_int_lvar 22@ > 23@
goto_if_false @DRONEOP_16732
21@ = 1376
gosub @DRONEOP_464
if 
  22@ == 2
goto_if_false @DRONEOP_16439
string_format 4@ {format} "The cops can see you!~n~Lose them first."
goto @DRONEOP_16472

:DRONEOP_16439
string_format 4@ {format} "The police found the van!"

:DRONEOP_16472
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

:DRONEOP_16732
22@ = 0
return 

:DRONEOP_16741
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
goto_if_false @DRONEOP_16836
sub_float_lvar_from_float_lvar 27@ -= 28@

:DRONEOP_16836
set_lvar_int_to_lvar_int 21@ = 24@
21@ += 4
gosub @DRONEOP_726
if 
  22@ == 1
goto_if_false @DRONEOP_16884
add_float_lvar_to_float_lvar 27@ += 28@

:DRONEOP_16884
set_lvar_int_to_lvar_int 21@ = 10@
gosub @DRONEOP_494
if 
  is_float_lvar_greater_than_float_lvar 19@ > 27@
goto_if_false @DRONEOP_16926
set_lvar_float_to_lvar_float 27@ = 19@

:DRONEOP_16926
set_lvar_int_to_lvar_int 21@ = 10@
21@ += 4
gosub @DRONEOP_494
if 
  is_float_lvar_greater_than_float_lvar 27@ > 19@
goto_if_false @DRONEOP_16975
set_lvar_float_to_lvar_float 27@ = 19@

:DRONEOP_16975
set_lvar_float_to_lvar_float 19@ = 27@
set_lvar_int_to_lvar_int 21@ = 25@
gosub @DRONEOP_554
return 

:DRONEOP_17000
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
goto_if_false @DRONEOP_17119
sub_float_lvar_from_float_lvar 11@ -= 27@
goto @DRONEOP_17127

:DRONEOP_17119
add_float_lvar_to_float_lvar 11@ += 27@

:DRONEOP_17127
if 
  11@ >= 360.0
goto_if_false @DRONEOP_17158
11@ -= 360.0

:DRONEOP_17158
if 
  0.0 > 11@
goto_if_false @DRONEOP_17189
11@ += 360.0

:DRONEOP_17189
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
goto_if_false @DRONEOP_17373
set_lvar_float_to_lvar_float 29@ = 30@

:DRONEOP_17373
21@ = 460
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_17430
22@ = 0
gosub @DRONEOP_524
set_lvar_float_to_lvar_float 14@ = 29@
return 

:DRONEOP_17430
31@ = 25.0
mult_float_lvar_by_float_lvar 31@ *= 18@
sub_float_lvar_from_float_lvar 29@ -= 14@
if 
  is_float_lvar_greater_than_float_lvar 29@ > 31@
goto_if_false @DRONEOP_17483
set_lvar_float_to_lvar_float 29@ = 31@

:DRONEOP_17483
31@ *= -1.0
if 
  is_float_lvar_greater_than_float_lvar 31@ > 29@
goto_if_false @DRONEOP_17520
set_lvar_float_to_lvar_float 29@ = 31@

:DRONEOP_17520
add_float_lvar_to_float_lvar 14@ += 29@
return 

:DRONEOP_17530
21@ = 52
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_17586
set_lvar_float_to_lvar_float 15@ = 5@
set_lvar_float_to_lvar_float 16@ = 6@
set_lvar_float_to_lvar_float 17@ = 7@

:DRONEOP_17586
27@, 28@ = get_pc_mouse_movement 
21@ = 68
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_17636
28@ *= -1.0

:DRONEOP_17636
21@ = 856
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 31@ = 19@
if 
  31@ > 0.9
goto_if_false @DRONEOP_17690
31@ = 0.9

:DRONEOP_17690
if 
  0.0 > 31@
goto_if_false @DRONEOP_17721
31@ = 0.0

:DRONEOP_17721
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
goto_if_false @DRONEOP_18039
29@ = 0.0
30@ = 1.0
goto @DRONEOP_18055

:DRONEOP_18039
div_float_lvar_by_float_lvar 29@ /= 31@
div_float_lvar_by_float_lvar 30@ /= 31@

:DRONEOP_18055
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
goto_if_false @DRONEOP_18258
div_float_lvar_by_float_lvar 19@ /= 31@
sub_float_lvar_from_float_lvar 15@ -= 12@
mult_float_lvar_by_float_lvar 15@ *= 19@
add_float_lvar_to_float_lvar 15@ += 12@
sub_float_lvar_from_float_lvar 16@ -= 13@
mult_float_lvar_by_float_lvar 16@ *= 19@
add_float_lvar_to_float_lvar 16@ += 13@

:DRONEOP_18258
30@ = get_ground_z_for_3d_coord 15@ {y} 16@ {z} 1000.0
if 
  30@ == 0.0
goto_if_false @DRONEOP_18297
return 

:DRONEOP_18297
sub_float_lvar_from_float_lvar 30@ -= 17@
set_lvar_float_to_lvar_float 31@ = 17@
sub_float_lvar_from_float_lvar 31@ -= 14@
if 
  -1.0 > 31@
goto_if_false @DRONEOP_18520
div_float_lvar_by_float_lvar 30@ /= 31@
30@ *= 0.5
if 
  30@ > 0.5
goto_if_false @DRONEOP_18391
30@ = 0.5

:DRONEOP_18391
if 
  -0.5 > 30@
goto_if_false @DRONEOP_18422
30@ = -0.5

:DRONEOP_18422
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

:DRONEOP_18520
30@ *= 0.5
add_float_lvar_to_float_lvar 17@ += 30@
return 

:DRONEOP_18540
26@ = 0
22@ = read_memory 12006427 {size} 1 {vp} False
if 
  22@ == 0
goto_if_false @DRONEOP_18586
goto @DRONEOP_18593

:DRONEOP_18586
26@ = 1

:DRONEOP_18593
22@ = read_memory 12006428 {size} 1 {vp} False
if 
  22@ == 0
goto_if_false @DRONEOP_18632
goto @DRONEOP_18639

:DRONEOP_18632
26@ = -1

:DRONEOP_18639
21@ = 40
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_18678
26@ = 1

:DRONEOP_18678
21@ = 44
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_18717
26@ = -1

:DRONEOP_18717
if 
  26@ == 0
goto_if_false @DRONEOP_18737
return 

:DRONEOP_18737
21@ = 108
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_18776
goto @DRONEOP_19147

:DRONEOP_18776
24@ = get_game_timer 
21@ = 468
gosub @DRONEOP_464
if 
  is_int_lvar_greater_than_int_lvar 22@ > 24@
goto_if_false @DRONEOP_18817
return 

:DRONEOP_18817
21@ = 396
gosub @DRONEOP_464
add_int_lvar_to_int_lvar 22@ += 26@
if 
  0 > 22@
goto_if_false @DRONEOP_18860
return 

:DRONEOP_18860
if 
  22@ > 5
goto_if_false @DRONEOP_18880
return 

:DRONEOP_18880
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

:DRONEOP_19004
if 
  22@ > 0
goto_if_false @DRONEOP_19046
29@ *= 2.0
22@ -= 1
goto @DRONEOP_19004

:DRONEOP_19046
set_lvar_float_to_lvar_float 28@ = 19@
div_float_lvar_by_float_lvar 28@ /= 29@
set_lvar_float_to_lvar_float 19@ = 29@
21@ = 400
gosub @DRONEOP_554
21@ = 244
gosub @DRONEOP_464
if 
  22@ >= 50
goto_if_false @DRONEOP_19125
goto @DRONEOP_19132

:DRONEOP_19125
22@ = 50

:DRONEOP_19132
camera_set_lerp_fov 27@ {to} 28@ {time} 22@ {ease} False
return 

:DRONEOP_19147
21@ = 400
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 30@ = 19@
set_lvar_float_to_lvar_float 29@ = 19@
if 
  26@ == 1
goto_if_false @DRONEOP_19213
29@ *= 1.1892
goto @DRONEOP_19223

:DRONEOP_19213
29@ /= 1.1892

:DRONEOP_19223
if 
  1.0 > 29@
goto_if_false @DRONEOP_19254
29@ = 1.0

:DRONEOP_19254
if 
  29@ > 32.0
goto_if_false @DRONEOP_19285
29@ = 32.0

:DRONEOP_19285
if 
  is_float_lvar_equal_to_float_lvar 29@ == 30@
goto_if_false @DRONEOP_19306
return 

:DRONEOP_19306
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

:DRONEOP_19391
21@ = 404
gosub @DRONEOP_464
23@ = 0
24@ = 0
if 
  22@ == 1
goto_if_false @DRONEOP_19445
23@ = 1

:DRONEOP_19445
if 
  22@ == 2
goto_if_false @DRONEOP_19470
24@ = 1

:DRONEOP_19470
write_memory 12845752 {size} 1 {value} 23@ {vp} False
write_memory 12845753 {size} 1 {value} 24@ {vp} False
return 

:DRONEOP_19500
21@ = 212
gosub @DRONEOP_464
if 
  22@ >= 100
goto_if_false @DRONEOP_19542
22@ = 1
return 

:DRONEOP_19542
8@ = 512

:DRONEOP_19550
set_lvar_int_to_lvar_int 21@ = 8@
gosub @DRONEOP_464
if 
  is_int_lvar_equal_to_int_lvar 22@ == 2@
goto_if_false @DRONEOP_19600
21@ += 4
gosub @DRONEOP_464
return 

:DRONEOP_19600
8@ += 8
if 
  8@ >= 640
goto_if_false @DRONEOP_19550
21@ = 212
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 9@ = 22@
10@ = generate_random_int_in_range 0 {max} 100
22@ = 0
if 
  is_int_lvar_greater_than_int_lvar 9@ > 10@
goto_if_false @DRONEOP_19691
22@ = 1

:DRONEOP_19691
set_lvar_int_to_lvar_int 10@ = 22@
21@ = 476
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 8@ = 22@
if and
  8@ >= 512
  640 > 8@
goto_if_false @DRONEOP_19756
goto @DRONEOP_19764

:DRONEOP_19756
8@ = 512

:DRONEOP_19764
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

:DRONEOP_19849
21@ = 96
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_20496
if 
  does_vehicle_exist 2@
goto_if_false @DRONEOP_20496
if 
  9@ == 1
goto_if_false @DRONEOP_19968
10@ = get_vehicle_pointer 2@
10@ += 312
22@ = 78
22@ += 4
call_method 5202976 {struct} 10@ {numArgs} 2 {pop} 0 {args} 0.0 22@ 

:DRONEOP_19968
8@ = get_game_timer 
21@ = 216
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@
if 
  23@ > 0
goto_if_false @DRONEOP_20021
goto @DRONEOP_20028

:DRONEOP_20021
23@ = 1

:DRONEOP_20028
wait 0
set_lvar_int_to_lvar_int 22@ = 23@
21@ = 1400
gosub @DRONEOP_524
gosub @DRONEOP_16312
21@ = 1400
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@
if 
  does_vehicle_exist 2@
goto_if_false @DRONEOP_20496
22@ = get_game_timer 
sub_int_lvar_from_int_lvar 22@ -= 8@
cset_lvar_float_to_lvar_int 27@ =# 22@
cset_lvar_float_to_lvar_int 28@ =# 23@
div_float_lvar_by_float_lvar 27@ /= 28@
if 
  27@ > 1.0
goto_if_false @DRONEOP_20169
27@ = 1.0

:DRONEOP_20169
if 
  9@ == 1
goto_if_false @DRONEOP_20254
28@ = 1.0
sub_float_lvar_from_float_lvar 28@ -= 27@
set_lvar_float_to_lvar_float 29@ = 28@
mult_float_lvar_by_float_lvar 29@ *= 28@
mult_float_lvar_by_float_lvar 29@ *= 28@
28@ = 1.0
sub_float_lvar_from_float_lvar 28@ -= 29@
goto @DRONEOP_20288

:DRONEOP_20254
set_lvar_float_to_lvar_float 29@ = 27@
mult_float_lvar_by_float_lvar 29@ *= 27@
28@ = 1.0
sub_float_lvar_from_float_lvar 28@ -= 29@

:DRONEOP_20288
open_car_door_a_bit 2@ {door} CarDoor.LeftRearDoor {value} 28@
open_car_door_a_bit 2@ {door} CarDoor.RightRearDoor {value} 28@
if 
  1.0 > 27@
goto_if_false @DRONEOP_20336
goto @DRONEOP_20028

:DRONEOP_20336
if 
  9@ == 0
goto_if_false @DRONEOP_20496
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

:DRONEOP_20496
return 

:DRONEOP_20498
21@ = 208
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_20655
request_model #DODO
load_all_models_now 
if 
  has_model_loaded #DODO
goto_if_false @DRONEOP_20655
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

:DRONEOP_20655
return 

:DRONEOP_20657
21@ = 472
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 10@ = 22@
if 
  10@ > 0
goto_if_false @DRONEOP_21508
if 
  does_vehicle_exist 10@
goto_if_false @DRONEOP_21508
27@ = sin 11@
28@ = cos 11@
set_lvar_float_to_lvar_float 31@ = 11@
21@ = 64
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_20831
27@ *= -1.0
28@ *= -1.0
31@ += 180.0
if 
  31@ >= 360.0
goto_if_false @DRONEOP_20831
31@ -= 360.0

:DRONEOP_20831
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
goto_if_false @DRONEOP_21112
div_float_lvar_by_float_lvar 29@ /= 19@
goto @DRONEOP_21122

:DRONEOP_21112
29@ = 1.0

:DRONEOP_21122
if 
  0.0 > 29@
goto_if_false @DRONEOP_21153
29@ = 0.0

:DRONEOP_21153
if 
  29@ > 1.0
goto_if_false @DRONEOP_21184
29@ = 1.0

:DRONEOP_21184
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
goto_if_false @DRONEOP_21508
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

:DRONEOP_21508
return 

:DRONEOP_21510
21@ = 472
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 10@ = 22@
if 
  10@ > 0
goto_if_false @DRONEOP_21622
if 
  does_vehicle_exist 10@
goto_if_false @DRONEOP_21600
23@ = get_vehicle_pointer 10@
23@ += 1060
write_memory 23@ {size} 1 {value} 255 {vp} False
delete_car 10@

:DRONEOP_21600
22@ = 0
21@ = 472
gosub @DRONEOP_524

:DRONEOP_21622
return 

:DRONEOP_21624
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
goto_if_false @DRONEOP_21792
21@ = 872
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 876
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 880
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@

:DRONEOP_21792
21@ = 116
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_22025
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

:DRONEOP_22025
21@ = 84
gosub @DRONEOP_464
draw_rect 27@ {y} 28@ {width} 29@ {height} 30@ {r} 25@ {g} 26@ {b} 23@ {a} 22@
return 

:DRONEOP_22067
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
goto_if_false @DRONEOP_22166
20@ *= 1.6
19@ *= 1.6

:DRONEOP_22166
if 
  9@ == 2
goto_if_false @DRONEOP_22222
21@ = 236
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
21@ = 240
gosub @DRONEOP_494

:DRONEOP_22222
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
goto_if_false @DRONEOP_22456
21@ = 124
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 120
gosub @DRONEOP_464
if 
  24@ > 0
goto_if_false @DRONEOP_22502
set_text_edge 24@ {red} 25@ {green} 26@ {blue} 23@ {alpha} 22@
goto @DRONEOP_22502

:DRONEOP_22456
21@ = 84
gosub @DRONEOP_464
if 
  24@ > 0
goto_if_false @DRONEOP_22502
set_text_edge 24@ {red} 0 {green} 0 {blue} 0 {alpha} 22@

:DRONEOP_22502
if 
  8@ == 1
goto_if_false @DRONEOP_22524
set_text_centre True

:DRONEOP_22524
if 
  8@ == 2
goto_if_false @DRONEOP_22546
set_text_right_justify True

:DRONEOP_22546
return 

:DRONEOP_22548
use_text_commands True
gosub @DRONEOP_22617
gosub @DRONEOP_24612
gosub @DRONEOP_25399
gosub @DRONEOP_26061
gosub @DRONEOP_26872
gosub @DRONEOP_27594
gosub @DRONEOP_37349
gosub @DRONEOP_23877
gosub @DRONEOP_28147
return 

:DRONEOP_22617
29@ = 8.0
30@ = 1.0
28@ = 224.0
27@ = 310.0
gosub @DRONEOP_21624
27@ = 330.0
gosub @DRONEOP_21624
29@ = 0.8
30@ = 8.0
27@ = 320.0
28@ = 213.0
gosub @DRONEOP_21624
28@ = 235.0
gosub @DRONEOP_21624
24@ = read_memory 12677188 {size} 4 {vp} False
25@ = read_memory 12677192 {size} 4 {vp} False
cset_lvar_float_to_lvar_int 27@ =# 24@
cset_lvar_float_to_lvar_int 28@ =# 25@
if 
  28@ > 1.0
goto_if_false @DRONEOP_22825
div_float_lvar_by_float_lvar 27@ /= 28@
goto @DRONEOP_22835

:DRONEOP_22825
27@ = 1.3333

:DRONEOP_22835
27@ *= 0.7
set_lvar_float_to_lvar_float 19@ = 27@
21@ = 1312
gosub @DRONEOP_554
21@ = 1280
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_23000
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
gosub @DRONEOP_23415
return 

:DRONEOP_23000
21@ = 408
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_23143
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
gosub @DRONEOP_23415
return 

:DRONEOP_23143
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

:DRONEOP_23258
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
goto_if_false @DRONEOP_23413
goto @DRONEOP_23258

:DRONEOP_23413
return 

:DRONEOP_23415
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
gosub @DRONEOP_21624
27@ = 320.0
add_float_lvar_to_float_lvar 27@ += 31@
gosub @DRONEOP_21624
21@ = 1320
gosub @DRONEOP_494
28@ = 224.0
add_float_lvar_to_float_lvar 28@ += 19@
gosub @DRONEOP_21624
27@ = 320.0
sub_float_lvar_from_float_lvar 27@ -= 31@
gosub @DRONEOP_21624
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
gosub @DRONEOP_21624
28@ = 224.0
add_float_lvar_to_float_lvar 28@ += 31@
gosub @DRONEOP_21624
21@ = 1316
gosub @DRONEOP_494
27@ = 320.0
add_float_lvar_to_float_lvar 27@ += 19@
gosub @DRONEOP_21624
28@ = 224.0
sub_float_lvar_from_float_lvar 28@ -= 31@
gosub @DRONEOP_21624
return 

:DRONEOP_23877
21@ = 1284
gosub @DRONEOP_464
23@ = get_game_timer 
if 
  is_int_lvar_greater_than_int_lvar 22@ > 23@
goto_if_false @DRONEOP_24514
23@ /= 125
set_lvar_int_to_lvar_int 24@ = 23@
24@ /= 2
24@ *= 2
if 
  is_int_lvar_equal_to_int_lvar 23@ == 24@
goto_if_false @DRONEOP_24514
21@ = 1288
gosub @DRONEOP_464
if 
  22@ == 2
goto_if_false @DRONEOP_24025
string_format 4@ {format} "MISSILES LEFT"
goto @DRONEOP_24084

:DRONEOP_24025
if 
  22@ == 1
goto_if_false @DRONEOP_24065
string_format 4@ {format} "NO LOCK"
goto @DRONEOP_24084

:DRONEOP_24065
string_format 4@ {format} "NO MISSILES"

:DRONEOP_24084
add_text_label 'DRN24' {text} 4@
22@ = 1
21@ = 1328
gosub @DRONEOP_524
27@ = 320.0
28@ = 98.0
29@ = 150.0
30@ = 1.0
gosub @DRONEOP_21624
28@ = 126.0
gosub @DRONEOP_21624
27@ = 245.0
28@ = 112.0
29@ = 0.8
30@ = 28.0
gosub @DRONEOP_21624
27@ = 395.0
gosub @DRONEOP_21624
22@ = 0
21@ = 1328
gosub @DRONEOP_524
27@ = 320.0
28@ = 103.0
8@ = 1
9@ = 1
gosub @DRONEOP_22067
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
goto_if_false @DRONEOP_24497
21@ = 124
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 120
gosub @DRONEOP_464
if 
  24@ > 0
goto_if_false @DRONEOP_24497
set_text_edge 24@ {red} 25@ {green} 26@ {blue} 23@ {alpha} 22@

:DRONEOP_24497
display_text 27@ {offsetTop} 28@ {key} 'DRN24'

:DRONEOP_24514
return 

:DRONEOP_24516
21@ = 852
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_24610
21@ = 1280
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_24596
22@ = 1
goto @DRONEOP_24603

:DRONEOP_24596
22@ = 0

:DRONEOP_24603
gosub @DRONEOP_524

:DRONEOP_24610
return 

:DRONEOP_24612
set_lvar_float_to_lvar_float 27@ = 15@
sub_float_lvar_from_float_lvar 27@ -= 12@
set_lvar_float_to_lvar_float 28@ = 16@
sub_float_lvar_from_float_lvar 28@ -= 13@
31@ = get_heading_from_vector_2d 27@ {y} 28@
31@ *= -1.0
31@ += 360.0
if 
  31@ >= 360.0
goto_if_false @DRONEOP_24706
31@ -= 360.0

:DRONEOP_24706
cset_lvar_int_to_lvar_float 8@ =# 31@
27@ = 320.0
28@ = 46.0
29@ = 160.0
30@ = 1.0
gosub @DRONEOP_21624
28@ = 50.0
29@ = 0.8
30@ = 7.0
gosub @DRONEOP_21624
string_format 4@ {format} "%03d" {args} 8@ 
add_text_label 'DRN01' {text} 4@
27@ = 320.0
28@ = 22.0
8@ = 1
9@ = 0
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN01'
cset_lvar_int_to_lvar_float 10@ =# 31@
10@ /= 10
10@ *= 10
set_lvar_int_to_lvar_int 22@ = 10@
22@ += 40
21@ = 464
gosub @DRONEOP_524
10@ -= 30

:DRONEOP_24944
set_lvar_int_to_lvar_int 24@ = 10@
cset_lvar_float_to_lvar_int 27@ =# 24@
sub_float_lvar_from_float_lvar 27@ -= 31@
if and
  40.0 >= 27@
  27@ >= -40.0
goto_if_false @DRONEOP_25356
27@ *= 2.0
27@ += 320.0
if 
  0 > 24@
goto_if_false @DRONEOP_25045
24@ += 360

:DRONEOP_25045
if 
  24@ >= 360
goto_if_false @DRONEOP_25072
24@ -= 360

:DRONEOP_25072
set_lvar_int_to_lvar_int 25@ = 24@
25@ /= 90
25@ *= 90
29@ = 0.8
if 
  is_int_lvar_equal_to_int_lvar 25@ == 24@
goto_if_false @DRONEOP_25329
if 
  24@ == 0
goto_if_false @DRONEOP_25150
string_format 4@ {format} "N"

:DRONEOP_25150
if 
  24@ == 90
goto_if_false @DRONEOP_25177
string_format 4@ {format} "E"

:DRONEOP_25177
if 
  24@ == 180
goto_if_false @DRONEOP_25205
string_format 4@ {format} "S"

:DRONEOP_25205
if 
  24@ == 270
goto_if_false @DRONEOP_25233
string_format 4@ {format} "W"

:DRONEOP_25233
28@ = 41.0
30@ = 10.0
gosub @DRONEOP_21624
add_text_label 'DRN02' {text} 4@
28@ = 52.0
8@ = 1
9@ = 0
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN02'
goto @DRONEOP_25356

:DRONEOP_25329
28@ = 43.0
30@ = 5.0
gosub @DRONEOP_21624

:DRONEOP_25356
10@ += 10
21@ = 464
gosub @DRONEOP_464
if 
  is_int_lvar_greater_than_int_lvar 10@ > 22@
goto_if_false @DRONEOP_24944
return 

:DRONEOP_25399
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
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN03'
string_format 4@ {format} "ACFT"
add_text_label 'DRN04' {text} 4@
28@ = 40.0
8@ = 2
9@ = 0
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN04'
cset_lvar_int_to_lvar_float 24@ =# 12@
cset_lvar_int_to_lvar_float 25@ =# 13@
string_format 4@ {format} "X %d  Y %d" {args} 24@ 25@ 
add_text_label 'DRN05' {text} 4@
28@ = 52.0
8@ = 2
9@ = 0
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN05'
27@ = 360.0
sub_float_lvar_from_float_lvar 27@ -= 11@
21@ = 64
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_25771
27@ += 180.0

:DRONEOP_25771
if 
  27@ >= 360.0
goto_if_false @DRONEOP_25809
27@ -= 360.0
goto @DRONEOP_25771

:DRONEOP_25809
cset_lvar_int_to_lvar_float 24@ =# 27@
string_format 4@ {format} "HDG %03d" {args} 24@ 
add_text_label 'DRN06' {text} 4@
27@ = 620.0
28@ = 64.0
8@ = 2
9@ = 0
gosub @DRONEOP_22067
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
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN07'
return 

:DRONEOP_26061
21@ = 400
gosub @DRONEOP_494
cset_lvar_int_to_lvar_float 24@ =# 19@
21@ = 404
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_26142
string_format 4@ {format} "x%d  NV" {args} 24@ 
goto @DRONEOP_26204

:DRONEOP_26142
if 
  22@ == 2
goto_if_false @DRONEOP_26186
string_format 4@ {format} "x%d  WHT" {args} 24@ 
goto @DRONEOP_26204

:DRONEOP_26186
string_format 4@ {format} "x%d  TV" {args} 24@ 

:DRONEOP_26204
add_text_label 'DRN08' {text} 4@
27@ = 20.0
28@ = 120.0
8@ = 0
9@ = 0
gosub @DRONEOP_22067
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
goto_if_false @DRONEOP_26390
string_format 4@ {format} "SPD %d KTS" {args} 24@ 
goto @DRONEOP_26412

:DRONEOP_26390
string_format 4@ {format} "SPD %d KM/H" {args} 24@ 

:DRONEOP_26412
add_text_label 'DRN09' {text} 4@
27@ = 20.0
28@ = 132.0
8@ = 0
9@ = 0
gosub @DRONEOP_22067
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
goto_if_false @DRONEOP_26597
string_format 4@ {format} "RAD %d FT" {args} 24@ 
goto @DRONEOP_26616

:DRONEOP_26597
string_format 4@ {format} "RAD %d M" {args} 24@ 

:DRONEOP_26616
add_text_label 'DRN10' {text} 4@
27@ = 20.0
28@ = 144.0
8@ = 0
9@ = 0
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN10'
set_lvar_float_to_lvar_float 27@ = 14@
sub_float_lvar_from_float_lvar 27@ -= 17@
27@ *= -1.0
28@ = get_distance_between_coords_2d 12@ {fromY} 13@ {toX} 15@ {toZ} 16@
31@ = get_heading_from_vector_2d 27@ {y} 28@
if 
  31@ > 180.0
goto_if_false @DRONEOP_26773
31@ -= 360.0

:DRONEOP_26773
cset_lvar_int_to_lvar_float 24@ =# 31@
string_format 4@ {format} "EL -%d" {args} 24@ 
add_text_label 'DRN11' {text} 4@
27@ = 20.0
28@ = 156.0
8@ = 0
9@ = 0
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN11'
return 

:DRONEOP_26872
string_format 4@ {format} "TGT"
add_text_label 'DRN12' {text} 4@
27@ = 620.0
28@ = 318.0
8@ = 2
9@ = 0
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN12'
cset_lvar_int_to_lvar_float 24@ =# 15@
cset_lvar_int_to_lvar_float 25@ =# 16@
string_format 4@ {format} "X %d  Y %d" {args} 24@ 25@ 
add_text_label 'DRN13' {text} 4@
27@ = 620.0
28@ = 330.0
8@ = 2
9@ = 0
gosub @DRONEOP_22067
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
gosub @DRONEOP_22067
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
goto_if_false @DRONEOP_27289
31@ -= 360.0

:DRONEOP_27289
cset_lvar_int_to_lvar_float 24@ =# 31@
string_format 4@ {format} "BRG %03d" {args} 24@ 
add_text_label 'DRN15' {text} 4@
27@ = 620.0
28@ = 354.0
8@ = 2
9@ = 0
gosub @DRONEOP_22067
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
goto_if_false @DRONEOP_27501
string_format 4@ {format} "RNG %d FT" {args} 24@ 
goto @DRONEOP_27520

:DRONEOP_27501
string_format 4@ {format} "RNG %d M" {args} 24@ 

:DRONEOP_27520
add_text_label 'DRN16' {text} 4@
27@ = 620.0
28@ = 366.0
8@ = 2
9@ = 0
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN16'
return 

:DRONEOP_27594
24@, 25@ = get_time_of_day 
string_format 4@ {format} "%02d:%02d" {args} 24@ 25@ 
add_text_label 'DRN17' {text} 4@
27@ = 320.0
28@ = 384.0
8@ = 1
9@ = 1
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN17'
21@ = 412
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 408
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_27789
string_format 4@ {format} "FIM-92 STINGER x%d" {args} 24@ 
goto @DRONEOP_27875

:DRONEOP_27789
if 
  22@ == 2
goto_if_false @DRONEOP_27844
string_format 4@ {format} "AGM-176 GRIFFIN x%d" {args} 24@ 
goto @DRONEOP_27875

:DRONEOP_27844
string_format 4@ {format} "AGM-114 HELLFIRE x%d" {args} 24@ 

:DRONEOP_27875
add_text_label 'DRN18' {text} 4@
27@ = 20.0
28@ = 378.0
8@ = 0
9@ = 0
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN18'
gosub @DRONEOP_36656
add_text_label 'DRN19' {text} 4@
27@ = 20.0
28@ = 390.0
8@ = 0
9@ = 0
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN19'
return 

:DRONEOP_28028
21@ = 232
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 22@
22@ = get_game_timer 
add_int_lvar_to_int_lvar 22@ += 23@
if 
  22@ == 0
goto_if_false @DRONEOP_28089
22@ = 1

:DRONEOP_28089
21@ = 496
gosub @DRONEOP_524
return 

:DRONEOP_28106
gosub @DRONEOP_464
if or
  48 > 22@
  22@ > 90
goto_if_false @DRONEOP_28145
22@ = 63

:DRONEOP_28145
return 

:DRONEOP_28147
21@ = 496
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_29206
23@ = get_game_timer 
if 
  is_int_lvar_greater_than_int_lvar 23@ > 22@
goto_if_false @DRONEOP_28220
22@ = 0
gosub @DRONEOP_524
return 

:DRONEOP_28220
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
gosub @DRONEOP_28106
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 52
gosub @DRONEOP_28106
set_lvar_int_to_lvar_int 25@ = 22@
string_format 4@ {format} "MOUSE aim   WHEEL zoom   %c vision   %c aim at van" {args} 24@ 25@ 
add_text_label 'DRN20' {text} 4@
gosub @DRONEOP_29208
28@ = 290.0
8@ = 1
9@ = 2
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN20'
21@ = 20
gosub @DRONEOP_28106
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 16
gosub @DRONEOP_28106
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 24
gosub @DRONEOP_28106
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 28
gosub @DRONEOP_28106
set_lvar_int_to_lvar_int 8@ = 22@
21@ = 32
gosub @DRONEOP_28106
set_lvar_int_to_lvar_int 9@ = 22@
21@ = 36
gosub @DRONEOP_28106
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
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN21'
21@ = 228
gosub @DRONEOP_28106
set_lvar_int_to_lvar_int 24@ = 22@
21@ = 56
gosub @DRONEOP_28106
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 252
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 852
gosub @DRONEOP_464
if and
  26@ == 1
  22@ == 2
goto_if_false @DRONEOP_28995
string_format 4@ {format} "LMB fire   RMB armed / photo   %c controls   %c exit" {args} 24@ 25@ 
goto @DRONEOP_29111

:DRONEOP_28995
21@ = 252
gosub @DRONEOP_28106
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 852
gosub @DRONEOP_28106
set_lvar_int_to_lvar_int 8@ = 22@
string_format 4@ {format} "%c fire   %c armed / photo   %c controls   %c exit" {args} 26@ 8@ 24@ 25@ 

:DRONEOP_29111
add_text_label 'DRN22' {text} 4@
21@ = 240
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 28@ = 19@
28@ *= 20.0
28@ += 290.0
8@ = 1
9@ = 2
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN22'

:DRONEOP_29206
return 

:DRONEOP_29208
27@ = 320.0
return 

:DRONEOP_29220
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
goto_if_false @DRONEOP_29466
22@ = 1

:DRONEOP_29466
25@ = read_memory 12677188 {size} 4 {vp} False
if 
  25@ > 0
goto_if_false @DRONEOP_29582
cset_lvar_float_to_lvar_int 19@ =# 25@
27@ *= 640.0
div_float_lvar_by_float_lvar 27@ /= 19@
25@ = read_memory 12677192 {size} 4 {vp} False
if 
  25@ > 0
goto_if_false @DRONEOP_29582
cset_lvar_float_to_lvar_int 19@ =# 25@
28@ *= 448.0
div_float_lvar_by_float_lvar 28@ /= 19@

:DRONEOP_29582
return 

:DRONEOP_29584
21@ = 1280
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_30032
21@ = 408
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_30032
21@ = 412
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_30032
8@ = -1
21@ = 836
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 31@ = 19@
21@ = 840
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
23@ = 0

:DRONEOP_29743
if 
  24@ = get_random_car_in_sphere_no_save_recursive 12@ {y} 13@ {z} 14@ {radius} 20@ {findNext} 23@ {skipWrecked} True
goto_if_false @DRONEOP_30014
23@ = 1
21@ = 472
gosub @DRONEOP_464
if 
  is_int_lvar_equal_to_int_lvar 22@ == 24@
goto_if_false @DRONEOP_29824
goto @DRONEOP_29743

:DRONEOP_29824
25@ = get_car_model 24@
if or
  is_this_model_a_heli 25@
  is_this_model_a_plane 25@
goto_if_false @DRONEOP_29743
27@, 28@, 29@ = get_car_coordinates 24@
30@ = get_ground_z_for_3d_coord 27@ {y} 28@ {z} 29@
30@ += 3.0
if 
  is_float_lvar_greater_than_float_lvar 29@ > 30@
goto_if_false @DRONEOP_29743
gosub @DRONEOP_29220
if 
  22@ == 1
goto_if_false @DRONEOP_29743
29@ = 320.0
19@ = 224.0
30@ = get_distance_between_coords_2d 27@ {fromY} 28@ {toX} 29@ {toZ} 19@
if 
  is_float_lvar_greater_than_float_lvar 31@ > 30@
goto_if_false @DRONEOP_29743
set_lvar_float_to_lvar_float 31@ = 30@
set_lvar_int_to_lvar_int 8@ = 24@
goto @DRONEOP_29743

:DRONEOP_30014
if 
  8@ == -1
goto_if_false @DRONEOP_30078

:DRONEOP_30032
22@ = -1
21@ = 928
gosub @DRONEOP_524
22@ = 0
21@ = 936
gosub @DRONEOP_524
return 

:DRONEOP_30078
24@ = get_game_timer 
21@ = 928
gosub @DRONEOP_464
if 
  is_int_lvar_equal_to_int_lvar 22@ == 8@
goto_if_false @DRONEOP_30231
21@ = 936
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_30299
21@ = 932
gosub @DRONEOP_464
sub_int_lvar_from_int_lvar 24@ -= 22@
21@ = 832
gosub @DRONEOP_464
if 
  is_int_lvar_greater_or_equal_to_int_lvar 24@ >= 22@
goto_if_false @DRONEOP_30299
22@ = 1
21@ = 936
gosub @DRONEOP_524
return 

:DRONEOP_30231
set_lvar_int_to_lvar_int 22@ = 8@
21@ = 928
gosub @DRONEOP_524
set_lvar_int_to_lvar_int 22@ = 24@
21@ = 932
gosub @DRONEOP_524
22@ = 0
21@ = 936
gosub @DRONEOP_524

:DRONEOP_30299
return 

:DRONEOP_30301
21@ = 252
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_31586
21@ = 1280
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_31588
21@ = 412
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_31507
21@ = 900
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_31586
24@ = get_game_timer 
21@ = 896
gosub @DRONEOP_464
if 
  is_int_lvar_greater_or_equal_to_int_lvar 24@ >= 22@
goto_if_false @DRONEOP_31586
if 
  has_model_loaded #MISSILE
goto_if_false @DRONEOP_31586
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
goto_if_false @DRONEOP_30673
21@ = 936
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_31521
21@ = 928
gosub @DRONEOP_464
if 
  does_vehicle_exist 22@
goto_if_false @DRONEOP_31521
21@ = 920
gosub @DRONEOP_524
27@, 28@, 29@ = get_car_coordinates 22@
goto @DRONEOP_30730

:DRONEOP_30673
set_lvar_float_to_lvar_float 27@ = 15@
set_lvar_float_to_lvar_float 28@ = 16@
set_lvar_float_to_lvar_float 29@ = 17@
if 
  26@ == 2
goto_if_false @DRONEOP_30730
23@ = get_vehicle_pointer 2@
24@ = 20

:DRONEOP_30730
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

:DRONEOP_30813
set_lvar_int_to_lvar_int 3@ = 8@
3@ *= 36
3@ += 13144488
3@ += 16
22@ = read_memory 3@ {size} 1 {vp} False
if 
  22@ == 0
goto_if_false @DRONEOP_30890
set_lvar_int_to_lvar_int 10@ = 8@
goto @DRONEOP_30922

:DRONEOP_30890
8@ += 1
if 
  32 > 8@
goto_if_false @DRONEOP_31586
goto @DRONEOP_30813

:DRONEOP_30922
sub_float_lvar_from_float_lvar 27@ -= 12@
sub_float_lvar_from_float_lvar 28@ -= 13@
sub_float_lvar_from_float_lvar 29@ -= 14@
29@ += 3.0
30@ = get_distance_between_coords_3d 27@ {fromY} 28@ {fromZ} 29@ {toX} 0.0 {toY} 0.0 {toZ} 0.0
if 
  1.0 > 30@
goto_if_false @DRONEOP_31016
30@ = 1.0

:DRONEOP_31016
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
goto_if_false @DRONEOP_31254
return 

:DRONEOP_31254
set_lvar_int_to_lvar_int 3@ = 10@
3@ *= 36
3@ += 13144488
3@ += 16
22@ = read_memory 3@ {size} 1 {vp} False
if 
  22@ == 1
goto_if_false @DRONEOP_31586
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
gosub @DRONEOP_34910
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

:DRONEOP_31507
22@ = 0
goto @DRONEOP_31528

:DRONEOP_31521
22@ = 1

:DRONEOP_31528
21@ = 1288
gosub @DRONEOP_524
21@ = 864
gosub @DRONEOP_464
23@ = get_game_timer 
add_int_lvar_to_int_lvar 22@ += 23@
21@ = 1284
gosub @DRONEOP_524

:DRONEOP_31586
return 

:DRONEOP_31588
24@ = get_game_timer 
21@ = 1332
gosub @DRONEOP_464
if 
  is_int_lvar_greater_or_equal_to_int_lvar 24@ >= 22@
goto_if_false @DRONEOP_32016
21@ = 1336
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_32016
22@ = read_memory 13150145 {size} 1 {vp} False
if 
  22@ == 0
goto_if_false @DRONEOP_32016
22@ = read_memory 12216368 {size} 1 {vp} False
21@ = 1340
gosub @DRONEOP_524
set_lvar_int_to_lvar_int 25@ = 22@
21@ = 884
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_31782
write_memory 12216368 {size} 1 {value} 1 {vp} False
25@ = 1

:DRONEOP_31782
if 
  25@ == 0
goto_if_false @DRONEOP_31814
22@ = 0
goto @DRONEOP_31857

:DRONEOP_31814
22@ = 1
21@ = 1344
gosub @DRONEOP_464
22@ += 1
gosub @DRONEOP_524
22@ = 1

:DRONEOP_31857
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
goto_if_false @DRONEOP_32016
gosub @DRONEOP_32189

:DRONEOP_32016
return 

:DRONEOP_32018
21@ = 1336
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_32134
22@ = read_memory 13150145 {size} 1 {vp} False
if 
  22@ == 0
goto_if_false @DRONEOP_32134

:DRONEOP_32083
21@ = 1340
gosub @DRONEOP_464
write_memory 12216368 {size} 1 {value} 22@ {vp} False
22@ = 0
21@ = 1336
gosub @DRONEOP_524

:DRONEOP_32134
return 

:DRONEOP_32136
21@ = 1336
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_32134
write_memory 13150145 {size} 1 {value} 0 {vp} False
goto @DRONEOP_32083

:DRONEOP_32189
call_method_return 5081280 {struct} 11925688 {numArgs} 2 {pop} 0 {args} 5 {var_funcRet} 143 22@ 
22@ = 255 & 22@
if 
  22@ == 0
goto_if_false @DRONEOP_32245
return 

:DRONEOP_32245
set_lvar_int_to_lvar_int 3@ = 0@
3@ += 1536
8@ = 0

:DRONEOP_32268
write_memory 3@ {size} 4 {value} 0 {vp} False
3@ += 4
8@ += 1
if 
  29 > 8@
goto_if_false @DRONEOP_32318
goto @DRONEOP_32268

:DRONEOP_32318
set_lvar_int_to_lvar_int 3@ = 0@
3@ += 1536
call_method 5176912 {struct} 3@ {numArgs} 14 {pop} 0 {args} 0 0.0 1 0 1.0 1.0 1.0 0.0 0.0 0.0 0.0 0 45 5 
call_method_return 5176080 {struct} 11938992 {numArgs} 1 {pop} 0 {args} 3@ {var_funcRet} 22@ 
return 

:DRONEOP_32426
21@ = 1776
gosub @DRONEOP_584
if 
  22@ == 1
goto_if_false @DRONEOP_33805
21@ = 412
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_33740
21@ = 900
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_33805
do_fade 600 {direction} Fade.Out
wait 650
gosub @DRONEOP_21510
22@ = read_memory 12045156 {size} 4 {vp} False
21@ = 1360
gosub @DRONEOP_524
21@ = 1788
gosub @DRONEOP_464
if 
  100 > 22@
goto_if_false @DRONEOP_32613
22@ = 100

:DRONEOP_32613
if 
  22@ > 400
goto_if_false @DRONEOP_32640
22@ = 400

:DRONEOP_32640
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

:DRONEOP_32742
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
goto_if_false @DRONEOP_32861
set_lvar_int_to_lvar_int 23@ = 22@

:DRONEOP_32861
21@ = 1364
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 23@
sub_int_lvar_from_int_lvar 24@ -= 22@
if 
  24@ > 59
goto_if_false @DRONEOP_32917
24@ = 59

:DRONEOP_32917
add_int_lvar_to_int_lvar 22@ += 24@
gosub @DRONEOP_524

:DRONEOP_32932
if 
  24@ > 0
goto_if_false @DRONEOP_33033
22@ = read_memory 12045188 {size} 4 {vp} False
23@ = read_memory 11993436 {size} 4 {vp} False
sub_int_lvar_from_int_lvar 22@ -= 23@
22@ -= 1
write_memory 11993432 {size} 4 {value} 22@ {vp} False
call_function 5426960 {numArgs} 0 {pop} 0
24@ -= 1
goto @DRONEOP_32932

:DRONEOP_33033
24@, 25@ = get_time_of_day 
string_format 4@ {format} "REARMING   %02d:%02d" {args} 24@ 25@ 
add_text_label 'DRN26' {text} 4@
string_format 4@ {format} "DRONE RETURNING TO BASE"
add_text_label 'DRN25' {text} 4@
27@ = 320.0
28@ = 195.0
8@ = 1
9@ = 1
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN25'
28@ = 228.0
8@ = 1
9@ = 0
gosub @DRONEOP_22067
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
goto_if_false @DRONEOP_32742
22@ = read_memory 12045188 {size} 4 {vp} False
write_memory 11993432 {size} 4 {value} 22@ {vp} False
21@ = 1360
gosub @DRONEOP_494
if or
  0.05 > 19@
  19@ > 10.0
goto_if_false @DRONEOP_33392
19@ = 1.0

:DRONEOP_33392
set_time_scale 19@
21@ = 408
gosub @DRONEOP_464
22@ *= 4
21@ = 1760
add_int_lvar_to_int_lvar 21@ += 22@
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_33467
goto @DRONEOP_33474

:DRONEOP_33467
22@ = 1

:DRONEOP_33474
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
gosub @DRONEOP_17000
set_fixed_camera_position 12@ {y} 13@ {z} 14@ {upVecOffsetX} 0.0 {upVecOffsetY} 0.0 {upVecOffsetZ} 0.0
point_camera_at_point 15@ {y} 16@ {z} 17@ {switchStyle} SwitchType.JumpCut
gosub @DRONEOP_20498
draw_rect 320.0 {y} 224.0 {width} 700.0 {height} 500.0 {r} 0 {g} 0 {b} 0 {a} 255
do_fade 0 {direction} Fade.Out
wait 0
do_fade 800 {direction} Fade.In
return 

:DRONEOP_33740
22@ = 2
21@ = 1288
gosub @DRONEOP_524
21@ = 864
gosub @DRONEOP_464
23@ = get_game_timer 
add_int_lvar_to_int_lvar 22@ += 23@
21@ = 1284
gosub @DRONEOP_524

:DRONEOP_33805
return 

:DRONEOP_33807
21@ = 900
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 9@ = 22@
if 
  9@ == 0
goto_if_false @DRONEOP_33850
return 

:DRONEOP_33850
21@ = 924
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 10@ = 22@
set_lvar_int_to_lvar_int 3@ = 10@
3@ *= 4
3@ += 13144336
22@ = read_memory 3@ {size} 4 {vp} False
if 
  is_int_lvar_equal_to_int_lvar 22@ == 9@
goto_if_false @DRONEOP_34711
set_lvar_int_to_lvar_int 3@ = 10@
3@ *= 36
3@ += 13144488
3@ += 16
22@ = read_memory 3@ {size} 1 {vp} False
if 
  22@ == 1
goto_if_false @DRONEOP_34711
21@ = 1368
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_34709
24@ = get_game_timer 
21@ = 916
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 23@ = 24@
sub_int_lvar_from_int_lvar 23@ -= 22@
if 
  15000 > 23@
goto_if_false @DRONEOP_34131
set_lvar_int_to_lvar_int 3@ = 10@
3@ *= 36
3@ += 13144488
3@ += 12
24@ += 2000
write_memory 3@ {size} 4 {value} 24@ {vp} False

:DRONEOP_34131
21@ = 408
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
if 
  26@ == 1
goto_if_false @DRONEOP_34602
21@ = 920
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
if 
  does_vehicle_exist 25@
goto_if_false @DRONEOP_34695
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
goto_if_false @DRONEOP_34418
set_lvar_int_to_lvar_int 3@ = 10@
3@ *= 36
3@ += 13144488
3@ += 12
write_memory 3@ {size} 4 {value} 1 {vp} False
22@ = 1
21@ = 1368
gosub @DRONEOP_524
return 

:DRONEOP_34418
21@ = 940
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
if 
  20@ > 5.0
goto_if_false @DRONEOP_34472
20@ = 5.0

:DRONEOP_34472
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
goto @DRONEOP_34626

:DRONEOP_34602
set_lvar_float_to_lvar_float 27@ = 15@
set_lvar_float_to_lvar_float 28@ = 16@
set_lvar_float_to_lvar_float 29@ = 17@

:DRONEOP_34626
set_lvar_float_to_lvar_float 19@ = 27@
21@ = 992
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 28@
21@ = 996
gosub @DRONEOP_554
set_lvar_float_to_lvar_float 19@ = 29@
21@ = 1000
gosub @DRONEOP_554

:DRONEOP_34695
25@ = 0
gosub @DRONEOP_34910

:DRONEOP_34709
return 

:DRONEOP_34711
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
goto_if_false @DRONEOP_34865
add_explosion 27@ {y} 28@ {z} 29@ {type} 22@

:DRONEOP_34865
gosub @DRONEOP_36313
21@ = 1388
gosub @DRONEOP_464
22@ += 1
gosub @DRONEOP_524
gosub @DRONEOP_36610
return 

:DRONEOP_34910
set_lvar_int_to_lvar_int 3@ = 9@
3@ += 20
8@ = read_memory 3@ {size} 4 {vp} False
if 
  8@ == 0
goto_if_false @DRONEOP_34957
return 

:DRONEOP_34957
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
goto_if_false @DRONEOP_35296
div_float_lvar_by_float_lvar 19@ /= 20@

:DRONEOP_35296
21@ = 940
gosub @DRONEOP_554
if 
  30@ > 0.5
goto_if_false @DRONEOP_36311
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
goto_if_false @DRONEOP_35450
goto @DRONEOP_35794

:DRONEOP_35450
21@ = 860
if 
  26@ == 1
goto_if_false @DRONEOP_35484
21@ = 1744

:DRONEOP_35484
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 30@ = 19@
mult_float_lvar_by_float_lvar 30@ *= 18@
if 
  30@ > 1.0
goto_if_false @DRONEOP_35538
30@ = 1.0

:DRONEOP_35538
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
goto_if_false @DRONEOP_36311
div_float_lvar_by_float_lvar 27@ /= 31@
div_float_lvar_by_float_lvar 28@ /= 31@
div_float_lvar_by_float_lvar 29@ /= 31@

:DRONEOP_35794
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
goto_if_false @DRONEOP_35950
div_float_lvar_by_float_lvar 19@ /= 31@
div_float_lvar_by_float_lvar 20@ /= 31@
goto @DRONEOP_35970

:DRONEOP_35950
19@ = 1.0
20@ = 0.0

:DRONEOP_35970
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

:DRONEOP_36311
return 

:DRONEOP_36313
set_lvar_int_to_lvar_int 22@ = 26@
22@ *= 4
21@ = 1728
add_int_lvar_to_int_lvar 21@ += 22@
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 25@ = 22@
if 
  25@ > 0
goto_if_false @DRONEOP_36608
20@ = 4.0
if 
  26@ == 1
goto_if_false @DRONEOP_36438
21@ = 1748
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 20@ = 19@
20@ += 4.0

:DRONEOP_36438
23@ = 0

:DRONEOP_36445
if 
  24@ = get_random_car_in_sphere_no_save_recursive 27@ {y} 28@ {z} 29@ {radius} 20@ {findNext} 23@ {skipWrecked} True
goto_if_false @DRONEOP_36608
23@ = 1
if 
  is_int_lvar_equal_to_int_lvar 24@ == 2@
goto_if_false @DRONEOP_36511
goto @DRONEOP_36445

:DRONEOP_36511
21@ = 472
gosub @DRONEOP_464
if 
  is_int_lvar_equal_to_int_lvar 22@ == 24@
goto_if_false @DRONEOP_36552
goto @DRONEOP_36445

:DRONEOP_36552
22@ = get_car_health 24@
sub_int_lvar_from_int_lvar 22@ -= 25@
if 
  1 > 22@
goto_if_false @DRONEOP_36593
22@ = 1

:DRONEOP_36593
set_car_health 24@ {health} 22@
goto @DRONEOP_36445

:DRONEOP_36608
return 

:DRONEOP_36610
22@ = 0
21@ = 900
gosub @DRONEOP_524
22@ = -1
21@ = 924
gosub @DRONEOP_524
return 

:DRONEOP_36656
21@ = 1280
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_36869
24@ = get_game_timer 
21@ = 1348
gosub @DRONEOP_464
if 
  is_int_lvar_greater_than_int_lvar 22@ > 24@
goto_if_false @DRONEOP_36842
21@ = 1352
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_36803
21@ = 1344
gosub @DRONEOP_464
string_format 4@ {format} "PHOTO %d SAVED" {args} 22@ 
return 

:DRONEOP_36803
string_format 4@ {format} "PHOTO NOT SAVED (GALLERY OFF)"
return 

:DRONEOP_36842
string_format 4@ {format} "PHOTO MODE  READY"
return 

:DRONEOP_36869
21@ = 408
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 26@ = 22@
21@ = 900
gosub @DRONEOP_464
if 
  22@ == 0
goto_if_false @DRONEOP_37250
21@ = 412
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_37197
24@ = get_game_timer 
21@ = 896
gosub @DRONEOP_464
sub_int_lvar_from_int_lvar 22@ -= 24@
if 
  22@ > 0
goto_if_false @DRONEOP_37042
22@ += 999
22@ /= 1000
string_format 4@ {format} "RELOAD %d" {args} 22@ 
return 

:DRONEOP_37042
if 
  26@ == 1
goto_if_false @DRONEOP_37182
21@ = 936
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_37115
string_format 4@ {format} "LOCKED  FIRE"
return 

:DRONEOP_37115
21@ = 928
gosub @DRONEOP_464
if 
  22@ > 0
goto_if_false @DRONEOP_37165
string_format 4@ {format} "LOCKING"
return 

:DRONEOP_37165
string_format 4@ {format} "NO LOCK"
return 

:DRONEOP_37182
string_format 4@ {format} "READY"
return 

:DRONEOP_37197
21@ = 1776
gosub @DRONEOP_28106
string_format 4@ {format} "EMPTY   %c RETURN TO BASE" {args} 22@ 
return 

:DRONEOP_37250
21@ = 940
gosub @DRONEOP_494
cset_lvar_int_to_lvar_float 22@ =# 19@
22@ += 1
if 
  26@ == 1
goto_if_false @DRONEOP_37324
string_format 4@ {format} "TRACK  TOF %d" {args} 22@ 
return 

:DRONEOP_37324
string_format 4@ {format} "LASE  TOF %d" {args} 22@ 
return 

:DRONEOP_37349
21@ = 408
gosub @DRONEOP_464
if 
  22@ == 1
goto_if_false @DRONEOP_37792
21@ = 928
gosub @DRONEOP_464
set_lvar_int_to_lvar_int 24@ = 22@
if 
  24@ > 0
goto_if_false @DRONEOP_37792
if 
  does_vehicle_exist 24@
goto_if_false @DRONEOP_37792
27@, 28@, 29@ = get_car_coordinates 24@
gosub @DRONEOP_29220
if 
  22@ == 1
goto_if_false @DRONEOP_37792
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
goto_if_false @DRONEOP_37572
goto @DRONEOP_37626

:DRONEOP_37572
24@ = get_game_timer 
24@ /= 150
set_lvar_int_to_lvar_int 25@ = 24@
25@ /= 2
25@ *= 2
if 
  is_int_lvar_equal_to_int_lvar 24@ == 25@
goto_if_false @DRONEOP_37792

:DRONEOP_37626
9@ = 12
gosub @DRONEOP_37794
if 
  10@ == 1
goto_if_false @DRONEOP_37792
9@ = 9
gosub @DRONEOP_37794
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
gosub @DRONEOP_22067
display_text 27@ {offsetTop} 28@ {key} 'DRN23'

:DRONEOP_37792
return 

:DRONEOP_37794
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
gosub @DRONEOP_21624
21@ = 1012
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 28@ = 19@
21@ = 1016
gosub @DRONEOP_494
add_float_lvar_to_float_lvar 28@ += 19@
gosub @DRONEOP_21624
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
gosub @DRONEOP_21624
21@ = 1008
gosub @DRONEOP_494
set_lvar_float_to_lvar_float 27@ = 19@
21@ = 1016
gosub @DRONEOP_494
add_float_lvar_to_float_lvar 27@ += 19@
gosub @DRONEOP_21624
return 

:DRONEOP_38163
hex
 00(2048)
end

:DRONEOP_40211
hex
 00(128)
end
