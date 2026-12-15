; Tricycle Racers CE
; Based on a decompilation from 2026-12-08 03:33:24

Include "Globals.bb"
Include "Data.bb"

Include "Include/AlphaGUI.bb"

Include "Components/bezier.bb"

Dim gamepowerup.alphagadget(0)
Dim gamesound%(0)
Dim languagetext$(0, 0)
Dim lightdirectx%(0)
Dim objectmesh%(0)
Dim objectpreview%(0)
Dim objectsurface%(0)
Dim objecttexture%(0)
Dim obj%(0)
Dim particlequadassigned%(0)
Dim particlequad%(0)
Dim playerbodytexture%(0)
Dim playercharacterb%(0)
Dim playercharacterg%(0)
Dim playercharacterr%(0)
Dim playercontrol%(0)
Dim playerheadtexture%(0)
Dim playerkey%(0, 0)
Dim playertriketexture%(0)
Dim powerupemittertype.emittertype(0)
Dim powerupname$(0)
Dim poweruptemplate%(0)
Dim poweruptexturegui%(0)
Dim poweruptexture%(0)
Dim scancodename$(0)
Dim startlightcube%(0)
Dim startlight%(0)
Dim tracklightpos#(0, 0)
Dim tracklighttexture%(0)
Dim tracklight%(0)
Dim treeleaftexture%(0)
Dim treetexture%(0)
Dim weaponemittertype.emittertype(0)
Dim weaponentity%(0)
Dim weapontexture%(0)
Dim worldambientcolor%(0, 0)
Dim worldcyclelightalpha#(0)
Dim worldheight#(0, 0)
Dim worldlightcolor%(0, 0)

Const INFINITY# = (999.0) ^ (99999.0)
Const NAN# = (-1.0) ^ (0.5)

Include "Functions/screenmodenew.bb"
Include "Functions/languagenew.bb"
Include "Functions/loadingscreen.bb"
Include "Functions/menunew.bb"
Include "Functions/editornew.bb"
Include "Functions/gamenew.bb"
Include "Functions/screenmodeload.bb"
Include "Functions/menudelete.bb"
Include "Functions/menuloadoptions.bb"
Include "Functions/objectinit.bb"
Include "Functions/worldnew.bb"
Include "Functions/powerupinit.bb"
Include "Functions/trackinit.bb"
Include "Functions/weaponinit.bb"
Include "Functions/emittersysteminit.bb"
Include "Functions/menuscenenew.bb"
Include "Functions/playerinit.bb"
Include "Functions/playernew.bb"
Include "Functions/playertrackposition.bb"
Include "Functions/playerupdate.bb"
Include "Functions/worldupdate.bb"
Include "Functions/worldupdatesky.bb"
Include "Functions/powerupupdate.bb"
Include "Functions/weaponupdate.bb"
Include "Functions/emitterupdate.bb"
Include "Functions/emitterrender.bb"
Include "Functions/menuupdatecustommaps.bb"
Include "Functions/menuupdatemaps.bb"
Include "Functions/menufindfollowplayer.bb"
Include "Functions/playerfindkeyname.bb"
Include "Functions/fadenew.bb"
Include "Functions/languagefindtext.bb"
Include "Functions/menusaveoptions.bb"
Include "Functions/trackloadbezier.bb"
Include "Functions/mapnew.bb"
Include "Functions/menucustommapsprev.bb"
Include "Functions/menucustommapsnext.bb"
Include "Functions/gameracenew.bb"
Include "Functions/menugetgamerace.bb"
Include "Functions/gameracedelete.bb"
Include "Functions/menuupdatemapsprev.bb"
Include "Functions/menuupdatemapsnext.bb"
Include "Functions/mapdelete.bb"
Include "Functions/menuupdate.bb"
Include "Functions/fadeupdate.bb"
Include "Functions/editordelete.bb"
Include "Functions/lightinit.bb"
Include "Functions/trackresetnew.bb"
Include "Functions/editorupdateimages.bb"
Include "Functions/trackupdate.bb"
Include "Functions/trackload.bb"
;Include "Functions/bezieraddto.bb"
Include "Functions/tracksave.bb"
Include "Functions/menuupdatefile.bb"
Include "Functions/trackloadtextures.bb"
;Include "Functions/beziernew.bb"
;Include "Functions/bezierconnect.bb"
;Include "Functions/bezierdelete.bb"
Include "Functions/editorupdatecamera.bb"
Include "Functions/objectreposition.bb"
Include "Functions/powerupreposition.bb"
;Include "Functions/bezierselect.bb"
;Include "Functions/beziermovepoint.bb"
;Include "Functions/bezierupdate.bb"
Include "Functions/objectselect.bb"
Include "Functions/objectcanplace.bb"
Include "Functions/objectnew.bb"
Include "Functions/objectdelete.bb"
Include "Functions/powerupselect.bb"
Include "Functions/powerupnew.bb"
Include "Functions/powerupdelete.bb"
Include "Functions/gamedelete.bb"
Include "Functions/playeraddcomputers.bb"
Include "Functions/objectdeleteall.bb"
Include "Functions/powerupdeleteall.bb"
Include "Functions/weapondeleteall.bb"
Include "Functions/worldfogupdate.bb"
Include "Functions/playerreset.bb"
Include "Functions/editorpoint.bb"
Include "Functions/lightupdate.bb"
Include "Functions/gameupdatescores.bb"
Include "Functions/gameupdatescoreboards.bb"
Include "Functions/gameupdate.bb"
Include "Functions/worldmaketrans.bb"
Include "Functions/winnernew.bb"
Include "Functions/screenmodesave.bb"
Include "Functions/objectclear.bb"
Include "Functions/powerupclear.bb"
Include "Functions/weaponclear.bb"
Include "Functions/trackclear.bb"
Include "Functions/worlddelete.bb"
Include "Functions/playerclear.bb"
Include "Functions/playerdeleteall.bb"
Include "Functions/emittersystemclear.bb"
Include "Functions/menuscenedelete.bb"
Include "Functions/menudefaultoptions.bb"
Include "Functions/treeinit.bb"
Include "Functions/objectcreatepreview.bb"
Include "Functions/treecluster.bb"
Include "Functions/worldskybox.bb"
Include "Functions/emittertypenew.bb"
Include "Functions/playerrandomname.bb"
Include "Functions/emitternew.bb"
Include "Functions/trackfind.bb"
Include "Functions/powerupcollide.bb"
Include "Functions/powerupuse.bb"
Include "Functions/playersort.bb"
Include "Functions/weapondelete.bb"
Include "Functions/bulletnew.bb"
Include "Functions/bulletupdate.bb"
Include "Functions/particlenew.bb"
Include "Functions/emitterdelete.bb"
Include "Functions/fadedelete.bb"
;Include "Functions/bezierfindload.bb"
;Include "Functions/bezierlength.bb"
Include "Functions/menuupdatecustommapsgadget.bb"
Include "Functions/lightdeleteall.bb"
Include "Functions/lightclear.bb"
Include "Functions/trackdelete.bb"
Include "Functions/tracknew.bb"
Include "Functions/objectupdate.bb"
Include "Functions/lightentity.bb"
Include "Functions/objectaddto.bb"
Include "Functions/powerupaddto.bb"
Include "Functions/poweruprepositionshadow.bb"
;Include "Functions/bezierfindsave.bb"
Include "Functions/treemove.bb"
Include "Functions/treedelete.bb"
Include "Functions/powerupcheckhit.bb"
Include "Functions/winnerdelete.bb"
Include "Functions/treeclear.bb"
Include "Functions/emittertypedelete.bb"
Include "Functions/bulletdeleteall.bb"
;Include "Functions/bezierdeleteall.bb"
Include "Functions/playerdelete.bb"
Include "Functions/emitterdeleteall.bb"
Include "Functions/treenew.bb"
Include "Functions/treeclusterdelete.bb"
Include "Functions/treeupdate.bb"
Include "Functions/weaponnew.bb"
Include "Functions/bulletdelete.bb"
Include "Functions/lightdelete.bb"
Include "Functions/lightnew.bb"
Include "Functions/lightdirectxnew.bb"
Include "Functions/treeclustersettype.bb"
Include "Functions/treeclusterclear.bb"
Include "Functions/treeclusterfind.bb"
Include "Functions/treegenerate.bb"
Include "Functions/treeclusterupdate.bb"
Include "Functions/particledelete.bb"
Include "Functions/particlestaticnew.bb"
Include "Functions/treeaddverts.bb"
Include "Functions/treeaddbranch.bb"

;Include "Types/bezier.bb"
Include "Types/bullet.bb"
Include "Types/emitter.bb"
Include "Types/emittertype.bb"
Include "Types/gamerace.bb"
Include "Types/light.bb"
Include "Types/lightdirectx.bb"
Include "Types/menucustommap.bb"
Include "Types/obj.bb"
Include "Types/particle.bb"
Include "Types/player.bb"
Include "Types/powerup.bb"
Include "Types/trackpiece.bb"
Include "Types/tree.bb"
Include "Types/treecluster.bb"
Include "Types/treeleaf.bb"
Include "Types/weapon.bb"

apptitle("Tricycle Racers CE", "")
hidepointer()
Dim playerkey%($01, $04)
Dim playercontrol%($01)
alphamousepointerhide = $00
Dim scancodename$($ED)
scancodename($01) = "Esc"
scancodename($02) = "1"
scancodename($03) = "2"
scancodename($04) = "3"
scancodename($05) = "4"
scancodename($06) = "5"
scancodename($07) = "6"
scancodename($08) = "7"
scancodename($09) = "8"
scancodename($0A) = "9"
scancodename($0B) = "0"
scancodename($0C) = "-"
scancodename($0D) = "="
scancodename($0E) = "Backspace"
scancodename($0F) = "Tab"
scancodename($10) = "Q"
scancodename($11) = "W"
scancodename($12) = "E"
scancodename($13) = "R"
scancodename($14) = "T"
scancodename($15) = "Y"
scancodename($16) = "U"
scancodename($17) = "I"
scancodename($18) = "O"
scancodename($19) = "P"
scancodename($1A) = "["
scancodename($1B) = "]"
scancodename($1C) = "Return"
scancodename($1D) = "L Ctrl"
scancodename($1E) = "A"
scancodename($1F) = "S"
scancodename($20) = "D"
scancodename($21) = "F"
scancodename($22) = "G"
scancodename($23) = "H"
scancodename($24) = "J"
scancodename($25) = "K"
scancodename($26) = "L"
scancodename($27) = ";"
scancodename($28) = "'"
scancodename($29) = " "
scancodename($2A) = "L Shift"
scancodename($2B) = "\"
scancodename($2C) = "Z"
scancodename($2D) = "X"
scancodename($2E) = "C"
scancodename($2F) = "V"
scancodename($30) = "B"
scancodename($31) = "N"
scancodename($32) = "M"
scancodename($33) = ","
scancodename($34) = "."
scancodename($35) = "/"
scancodename($36) = "R Shift"
scancodename($37) = "*"
scancodename($38) = "L Alt"
scancodename($39) = "Space"
scancodename($3A) = "Capital"
scancodename($3B) = "F1"
scancodename($3C) = "F2"
scancodename($3D) = "F3"
scancodename($3E) = "F4"
scancodename($3F) = "F5"
scancodename($40) = "F6"
scancodename($41) = "F7"
scancodename($42) = "F8"
scancodename($43) = "F9"
scancodename($44) = "F10"
scancodename($45) = "NumLock"
scancodename($46) = "Scroll Lock"
scancodename($47) = "N 7"
scancodename($48) = "N 8"
scancodename($49) = "N 9"
scancodename($4A) = "-"
scancodename($4B) = "N 4"
scancodename($4C) = "N 5"
scancodename($4D) = "N 6"
scancodename($4E) = "+"
scancodename($4F) = "N 1"
scancodename($50) = "N 2"
scancodename($51) = "N 3"
scancodename($52) = "N 0"
scancodename($53) = "."
scancodename($56) = "<"
scancodename($57) = "F11"
scancodename($58) = "F12"
scancodename($64) = "F13"
scancodename($65) = "F14"
scancodename($66) = "F15"
scancodename($70) = "Kana"
scancodename($73) = "ABNT_C1"
scancodename($79) = "Convert"
scancodename($7B) = "NoConvert"
scancodename($7D) = "Yen"
scancodename($7E) = "ABNT_C2"
scancodename($8D) = "="
scancodename($90) = "PrevTrack"
scancodename($91) = "AT"
scancodename($92) = ":"
scancodename($93) = "_"
scancodename($94) = "Kanji"
scancodename($95) = "Stop"
scancodename($96) = "AX"
scancodename($97) = "Unlabeled"
scancodename($99) = "Next track"
scancodename($9C) = "Enter"
scancodename($9D) = "R Ctrl"
scancodename($A0) = "Mute"
scancodename($A1) = "Calculator"
scancodename($A2) = "Play/Pause"
scancodename($A4) = "Media Stop"
scancodename($AE) = "Volume Down"
scancodename($B0) = "Volume Up"
scancodename($B2) = "Web Home"
scancodename($B3) = ","
scancodename($B5) = "/"
scancodename($B7) = "SysReq"
scancodename($B8) = "R Alt"
scancodename($C5) = "Pause"
scancodename($C7) = "Home"
scancodename($C8) = "Up"
scancodename($C9) = "Page Up"
scancodename($CB) = "Left"
scancodename($CD) = "Right"
scancodename($CF) = "End"
scancodename($D0) = "Down"
scancodename($D1) = "Next"
scancodename($D2) = "Insert"
scancodename($D3) = "Delete"
scancodename($DB) = "Left Windows"
scancodename($DC) = "Right Windows"
scancodename($DD) = "Apps"
scancodename($DE) = "Power"
scancodename($DF) = "Sleep"
scancodename($E3) = "Wake"
scancodename($E5) = "Web Search"
scancodename($E6) = "Web Favorites"
scancodename($E7) = "Web Refresh"
scancodename($E8) = "Web Stop"
scancodename($E9) = "Web Forward"
scancodename($EA) = "Web Back"
scancodename($EB) = "My Computer"
scancodename($EC) = "Mail"
scancodename($ED) = "Media Select"
Dim languagetext$($64, $01)
fadecomplete = $01
Dim gamepowerup.alphagadget($02)
Dim startlightcube%($03)
Dim startlight%($02)
Dim gamesound%($0A)
Dim poweruptemplate%($14)
Dim poweruptexture%($14)
Dim poweruptexturegui%($1E)
Dim powerupemittertype.emittertype($02)
Dim powerupname$($32)
Dim worldheight#($FF, $FF)
Dim worldambientcolor%($09, $02)
Dim worldlightcolor%($09, $02)
Dim worldcyclelightalpha#($09)
Dim playerheadtexture%($0A)
Dim playerbodytexture%($0A)
Dim playercharacterr%($0A)
Dim playercharacterg%($0A)
Dim playercharacterb%($0A)
Dim playertriketexture%($00)
menucustomlaps = $05
Dim weaponentity%($64)
Dim weapontexture%($64)
Dim weaponemittertype.emittertype($64)
Dim objecttexture%($0A)
Dim objectmesh%($0A)
Dim objectsurface%($0A)
Dim objectpreview%($0A)
Dim obj%($0A)
Dim treetexture%($0A)
Dim treeleaftexture%($0A)
Dim tracklight%($09)
Dim tracklightpos#($09, $03)
Dim tracklighttexture%($09)
Dim particlequad%($00)
Dim particlequadassigned%($00)
Dim lightdirectx%($06)
seedrnd(millisecs())
; TODO: framerate config and proper delta time
gamefps = $32
screenmodenew()
languagenew("Language\0")
collisions($02, $01, $02, $02)
collisions($02, $03, $02, $02)
collisions($02, $04, $02, $02)
loadingscreen()
music = loadsound("sounds\music.ogg")
loopsound(music)
Repeat
    Select menunew()
        Case $00
            end()
        Case $01
            editornew()
        Case $02
            gamenew($00)
        Case $03
            gamenew($01)
    End Select
Forever