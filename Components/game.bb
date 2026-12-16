Dialect "secure"

Type gamerace
    Field Field0$
    Field Field1%
    Field Field2.player
End Type

Global gamecamera%
Global gamecamera2%
Global gamecamerapivot%
Global gamecamerapivot2%
Global gameendtimer%
Global gameevent%
Global gameeventmenuremember$
Global gameeventremember%
Global gamefps%
Global gamemenuhandle%
Global gamerace.gamerace
Global gameraceover%
Global gamestarttimer%
Global gametype%
Global gamevolume#
Global gameworldchampionshipimage%

Dim gamepowerup.alphagadget($02)
Dim gamesound%($0A)

Function gamedelete%()
    Local local0%
    loadingscreen()
    worlddelete()
    powerupdeleteall()
    powerupclear()
    objectdeleteall()
    objectclear()
    trackclear()
    trackdelete()
    playerclear()
    playerdeleteall()
    weapondeleteall()
    weaponclear()
    lightclear()
    lightdeleteall()
    emittersystemclear()
    mapdelete()
    For local0 = $00 To $03 Step $01
        If (gamesound(local0) <> $00) Then
            freesound(gamesound(local0))
            gamesound(local0) = $00
        EndIf
    Next
    If (gameworldchampionshipimage <> $00) Then
        freetexture(gameworldchampionshipimage)
        gameworldchampionshipimage = $00
    EndIf
    If (gamecamera <> $00) Then
        freeentity(gamecamera)
        gamecamera = $00
    EndIf
    If (gamecamerapivot <> $00) Then
        freeentity(gamecamerapivot)
        gamecamerapivot = $00
    EndIf
    If (gamecamera2 <> $00) Then
        freeentity(gamecamera2)
        gamecamera2 = $00
    EndIf
    If (gamecamerapivot2 <> $00) Then
        freeentity(gamecamerapivot2)
        gamecamerapivot2 = $00
    EndIf
    Return $00
End Function

Function gamenew%(arg0%)
    Local local0%
    Local local1%
    Local local2.alphagadget
    Local local3.alphagadget
    Local local4%
    Local local5%
    Local local7%
    Local local8%
    Local local10.player
    Local local11%
    Local local12%
    Local local13#
    Local local14#
    Local local20%
    Local local21$
    Local local23%
    Local local24%
    Local local25%
    Local local26#
    Local local27%
    Local local29.player
    Local local30.player
    Local local31.player
    Local local32$
    Local local33%
    Local local34%
    Local local35%
    gametype = arg0
    gamedelete()
    For local0 = $00 To $03 Step $01
        gamesound(local0) = Load3DSound((("Sounds\Sound" + (Str local0)) + ".wav"))
    Next
    gamecamerapivot = CreatePivot($00)
    gamecamera = CreateCamera($00)
    PositionEntity(gamecamera, 10.0, 30.0, 10.0, $00)
    CameraClsMode(gamecamera, $00, $01)
    If (menunumberplayers = $01) Then
        CameraZoom(gamecamera, 1.5)
        CameraViewport(gamecamera, $00, $00, (Int ((Float GraphicsWidth()) * 0.5)), GraphicsHeight())
        gamecamerapivot2 = CreatePivot($00)
        gamecamera2 = CreateCamera($00)
        CameraZoom(gamecamera2, 1.5)
        CameraClsMode(gamecamera2, $00, $01)
        PositionEntity(gamecamera2, 10.0, 30.0, 10.0, $00)
        CameraViewport(gamecamera2, (Int ((Float GraphicsWidth()) * 0.5)), $00, (Int ((Float GraphicsWidth()) * 0.5)), GraphicsHeight())
    EndIf
    local1 = CreateListener(gamecamera, 0.1, 1.0, 1.0)
    alphainit(-4096,-4096,-4096)
    gamemenuhandle = alphaguiload("Gfx\Game.gui", $00, $00, $00, $00)
    alphapointer("Gfx\pointer.png", $33, 1.0, 1.0)
    alphapointerhide()
    For local2 = Each alphagadget
        If (local2\id <> "") Then
            alphasettext(local2\id, languagefindtext(local2\id), $FFFFFFFF)
        EndIf
    Next
    If (menunumberplayers = $00) Then
        local3 = alphagethandle("speedometerarrow")
        local4 = CreatePivot(alphacamerapivot)
        PositionEntity(local4, (Float (local3\x + (local3\wid Sar $01))), (Float (local3\y + (local3\hei Sar $01))), 0.0, $00)
        EntityParent(local3\e[$00], local4, $01)
        gamepowerup($00) = alphagethandle("powerup0")
        HideEntity(gamepowerup($00)\e[$00])
        alphasettext("powerupname0", "", $FFFFFFFF)
    Else
        local3 = alphagethandle("speedometerarrow1")
        local4 = CreatePivot(alphacamerapivot)
        PositionEntity(local4, (Float (local3\x + (local3\wid Sar $01))), (Float (local3\y + (local3\hei Sar $01))), 0.0, $00)
        EntityParent(local3\e[$00], local4, $01)
        local3 = alphagethandle("speedometerarrow2")
        local5 = CreatePivot(alphacamerapivot)
        PositionEntity(local5, (Float (local3\x + (local3\wid Sar $01))), (Float (local3\y + (local3\hei Sar $01))), 0.0, $00)
        EntityParent(local3\e[$00], local5, $01)
        gamepowerup($00) = alphagethandle("powerup1")
        HideEntity(gamepowerup($00)\e[$00])
        gamepowerup($01) = alphagethandle("powerup2")
        HideEntity(gamepowerup($01)\e[$00])
        alphasettext("powerupname1", "", $FFFFFFFF)
        alphasettext("powerupname2", "", $FFFFFFFF)
        alphamenuset("Main2")
    EndIf
    startlightcube($00) = CreateCube($00)
    ScaleMesh(startlightcube($00), 1.0, 2.5, 1.0)
    EntityColor(startlightcube($00), 0.0, 0.0, 0.0)
    startlightcube($01) = CreateSphere($0C, startlightcube($00))
    ScaleMesh(startlightcube($01), 0.4, 0.4, 0.4)
    PositionEntity(startlightcube($01), 0.0, 1.5, -1.0, $00)
    EntityColor(startlightcube($01), 255.0, 0.0, 0.0)
    startlightcube($02) = CreateSphere($0C, startlightcube($00))
    ScaleMesh(startlightcube($02), 0.4, 0.4, 0.4)
    PositionEntity(startlightcube($02), 0.0, 0.0, -1.0, $00)
    EntityColor(startlightcube($02), 255.0, 0.0, 0.0)
    startlightcube($03) = CreateSphere($0C, startlightcube($00))
    ScaleMesh(startlightcube($03), 0.4, 0.4, 0.4)
    PositionEntity(startlightcube($03), 0.0, -1.5, -1.0, $00)
    EntityColor(startlightcube($03), 0.0, 0.0, 0.0)
    For local0 = $00 To $02 Step $01
        startlight(local0) = LoadSprite("Gfx\Particle1.png", $01, startlightcube(($01 + local0)))
        ScaleSprite(startlight(local0), 1.5, 1.5)
        SpriteViewMode(startlight(local0), $02)
        MoveEntity(startlight(local0), 0.0, 0.0, -0.4)
        EntityBlend(startlight(local0), $03)
        EntityColor(startlight(local0), 255.0, 0.0, 0.0)
        EntityAlpha(startlight(local0), 0.0)
        EntityBlend(startlightcube(($01 + local0)), $01)
        EntityColor(startlightcube(($01 + local0)), 0.0, 0.0, 0.0)
    Next
    EntityColor(startlight($02), 0.0, 255.0, 0.0)
    MoveEntity(startlightcube($00), 0.0, 5.0, 14.0)
    EntityParent(startlightcube($00), gamecamera, $00)
    emittersysteminit()
    powerupinit()
    weaponinit()
    objectinit()
    lightinit()
    playerinit()
    gamerace = (First gamerace)
    Select gametype
        Case $00
            player1 = playernew(player1name, player1character, $FF, $FF, $FF, $01)
            If (menunumberplayers = $01) Then
                player2 = playernew(player2name, player2character, $FF, $FF, $FF, $02)
            EndIf
            playeraddcomputers((7 - menunumberplayers))
            Delete Each gamerace
            local7 = $00
            While (FileType(("Gfx\" + (Str local7))) = $01)
                local7 = (local7 + $01)
            Wend
            local7 = (local7 - $01)
            For local0 = $00 To local7 Step $01
                gamerace = (New gamerace)
                gamerace\Field0 = (Str local0)
                gamerace\Field1 = $05
            Next
            gamerace = (First gamerace)
        Case $01
            player1 = playernew(player1name, player1character, $FF, $FF, $FF, $01)
            If (menunumberplayers = $01) Then
                player2 = playernew(player2name, player2character, $FF, $FF, $FF, $02)
            EndIf
            playeraddcomputers((7 - menunumberplayers))
    End Select
    If (menunumberplayers = $00) Then
        For local0 = $00 To $03 Step $01
            If (JoyType(local0) > $00) Then
                player1\Field3 = local0
                Exit
            EndIf
        Next
    ElseIf (((playercontrol($00) = $01) And (playercontrol($01) = $01)) <> 0) Then
        local8 = $00
        For local0 = $00 To $03 Step $01
            If (JoyType(local0) > $00) Then
                If (local8 = $00) Then
                    player1\Field3 = local0
                ElseIf (local8 = $01) Then
                    player2\Field3 = local0
                EndIf
                local8 = (local8 + $01)
            EndIf
        Next
    ElseIf (((playercontrol($00) = $01) And (playercontrol($01) = $00)) <> 0) Then
        For local0 = $00 To $03 Step $01
            If (JoyType(local0) > $00) Then
                player1\Field3 = local0
                Exit
            EndIf
        Next
    ElseIf (((playercontrol($00) = $00) And (playercontrol($01) = $01)) <> 0) Then
        For local0 = $00 To $03 Step $01
            If (JoyType(local0) > $00) Then
                player2\Field3 = local0
                Exit
            EndIf
        Next
    EndIf
    trackinit()
    Repeat
        objectdeleteall()
        powerupdeleteall()
        weapondeleteall()
        gameevent = $00
        Select gametype
            Case $00
                If (menunumberplayers = $00) Then
                    alphamenuset("Main1")
                Else
                    alphamenuset("Main2")
                EndIf
                trackload(("gfx\" + gamerace\Field0), $00)
            Case $01
                trackload(("Tracks\" + gamerace\Field0), $00)
                If (menunumberplayers = $00) Then
                    alphamenuset("Main1")
                Else
                    alphamenuset("Main2")
                EndIf
        End Select
        playertrackposition()
        If (menunumberplayers = $00) Then
            alphasettext("lap", ("Lap 1/" + (Str gamerace\Field1)), $FFFFFFFF)
            player1\Field2 = $01
            mapnew(gamecamera, 0.01)
            worldfogupdate(gamecamera)
            ScaleEntity(gamecamera, 1.0, 1.0, 1.0, $00)
        Else
            alphasettext("lap1", ("Lap 1/" + (Str gamerace\Field1)), $FFFFFFFF)
            player1\Field2 = $01
            alphasettext("lap2", ("Lap 1/" + (Str gamerace\Field1)), $FFFFFFFF)
            player2\Field2 = $02
            mapnew(gamecamera, 0.01)
            worldfogupdate(gamecamera)
            worldfogupdate(gamecamera2)
            PositionEntity(mapentity, -1.25, 1.0, 2.0, $00)
            ScaleEntity(gamecamera2, 1.0, 1.0, 1.0, $00)
        EndIf
        playerreset()
        ShowEntity(startlightcube($00))
        For local0 = $00 To $02 Step $01
            EntityColor(startlight(local0), 255.0, 0.0, 0.0)
            EntityAlpha(startlight(local0), 0.0)
            EntityColor(startlightcube(($01 + local0)), 0.0, 0.0, 0.0)
        Next
        EntityColor(startlight($02), 0.0, 255.0, 0.0)
        TFormPoint(0.0, 5.0, -7.0, player1\Field4, $00)
        PositionEntity(gamecamera, TFormedX(), TFormedY(), TFormedZ(), $01)
        TFormPoint(0.0, 5.0, -4.0, player1\Field4, $00)
        PositionEntity(gamecamerapivot, TFormedX(), TFormedY(), TFormedZ(), $01)
        editorpoint(gamecamera, TFormedX(), TFormedY(), TFormedZ())
        HideEntity(gamepowerup($00)\e[$00])
        alphasettext("powerupname0", "", $FFFFFFFF)
        If (menunumberplayers = $01) Then
            TFormPoint(0.0, 5.0, -7.0, player2\Field4, $00)
            PositionEntity(gamecamera2, TFormedX(), TFormedY(), TFormedZ(), $01)
            TFormPoint(0.0, 5.0, -4.0, player2\Field4, $00)
            PositionEntity(gamecamerapivot2, TFormedX(), TFormedY(), TFormedZ(), $01)
            editorpoint(gamecamera2, TFormedX(), TFormedY(), TFormedZ())
            HideEntity(gamepowerup($01)\e[$00])
            alphasettext("powerupname1", "", $FFFFFFFF)
            alphasettext("powerupname2", "", $FFFFFFFF)
        EndIf
        gamestarttimer = (MilliSecs() + $3E8)
        UpdateNormals(track)
        For local10 = Each player
            If (local10\Field2 > $00) Then
                lightupdate(EntityX(local10\Field4, $01), EntityY(local10\Field4, $01), EntityZ(local10\Field4, $01))
            EndIf
        Next
        fadenew($00, $00, $00, $00)
        local11 = ($3E8 / gamefps)
        local12 = (MilliSecs() - local11)
        Repeat
            alphagui()
            local13 = Sqr((((player1\Field20 * player1\Field20) + (player1\Field21 * player1\Field21)) + (player1\Field22 * player1\Field22)))
            local14 = ((local13 * 90.0) + -135.0)
            If (135.0 < local14) Then
                local14 = 135.0
            EndIf
            RotateEntity(local4, 0.0, 0.0, local14, $00)
            If (menunumberplayers = $01) Then
                local13 = Sqr((((player2\Field20 * player2\Field20) + (player2\Field21 * player2\Field21)) + (player2\Field22 * player2\Field22)))
                local14 = ((local13 * 90.0) + -135.0)
                If (135.0 < local14) Then
                    local14 = 135.0
                EndIf
                RotateEntity(local5, 0.0, 0.0, local14, $00)
            EndIf
            Select gameevent
                Case $00
                    If (MilliSecs() > gamestarttimer) Then
                        gameevent = $01
                    EndIf
                Case $01,$02,$03
                    If (MilliSecs() > gamestarttimer) Then
                        Select gameevent
                            Case $01
                                EntityColor(startlightcube($01), 255.0, 0.0, 0.0)
                                EntityAlpha(startlight($00), 1.0)
                            Case $02
                                EntityColor(startlightcube($02), 255.0, 0.0, 0.0)
                                EntityAlpha(startlight($01), 1.0)
                            Case $03
                                EntityColor(startlightcube($03), 0.0, 255.0, 0.0)
                                EntityAlpha(startlight($02), 1.0)
                        End Select
                        gameevent = (gameevent + $01)
                        gamestarttimer = (MilliSecs() + $3E8)
                    EndIf
                Case $04
                    If (MilliSecs() > gamestarttimer) Then
                        HideEntity(startlightcube($00))
                    EndIf
                    If (menunumberplayers = $00) Then
                        If (player1\Field42 > $00) Then
                            player1\Field2 = $00
                            gameevent = $05
                            gameupdatescores()
                            gameendtimer = (MilliSecs() + $DAC)
                            Select player1\Field38
                                Case $00
                                    alphasettext("placeposition", "1st", $FFFFFFFF)
                                    alphasettext("position", "1st", $FFFFFFFF)
                                Case $01
                                    alphasettext("placeposition", "2nd", $FFFFFFFF)
                                    alphasettext("position", "2nd", $FFFFFFFF)
                                Case $02
                                    alphasettext("placeposition", "3rd", $FFFFFFFF)
                                    alphasettext("position", "3rd", $FFFFFFFF)
                                Default
                                    alphasettext("placeposition", ((Str (player1\Field38 + $01)) + "th"), $FFFFFFFF)
                                    alphasettext("position", ((Str (player1\Field38 + $01)) + "th"), $FFFFFFFF)
                            End Select
                            alphashow("placeposition")
                        EndIf
                    Else
                        If (((player1\Field42 > $00) And (player2\Field42 > $00)) <> 0) Then
                            gameevent = $05
                            gameupdatescores()
                            gameendtimer = (MilliSecs() + $DAC)
                        EndIf
                        If (player1\Field42 > $00) Then
                            If (player1\Field2 > $00) Then
                                player1\Field2 = $00
                                Select player1\Field38
                                    Case $00
                                        alphasettext("placeposition1", "1st", $FFFFFFFF)
                                        alphasettext("position1", "1st", $FFFFFFFF)
                                    Case $01
                                        alphasettext("placeposition1", "2nd", $FFFFFFFF)
                                        alphasettext("position1", "2nd", $FFFFFFFF)
                                    Case $02
                                        alphasettext("placeposition1", "3rd", $FFFFFFFF)
                                        alphasettext("position1", "3rd", $FFFFFFFF)
                                    Default
                                        alphasettext("placeposition1", ((Str (player1\Field38 + $01)) + "th"), $FFFFFFFF)
                                        alphasettext("position1", ((Str (player1\Field38 + $01)) + "th"), $FFFFFFFF)
                                End Select
                                alphashow("placeposition1")
                            EndIf
                        EndIf
                        If (player2\Field42 > $00) Then
                            If (player2\Field2 > $00) Then
                                player2\Field2 = $00
                                Select player2\Field38
                                    Case $00
                                        alphasettext("placeposition2", "1st", $FFFFFFFF)
                                        alphasettext("position2", "1st", $FFFFFFFF)
                                    Case $01
                                        alphasettext("placeposition2", "2nd", $FFFFFFFF)
                                        alphasettext("position2", "2nd", $FFFFFFFF)
                                    Case $02
                                        alphasettext("placeposition2", "3rd", $FFFFFFFF)
                                        alphasettext("position2", "3rd", $FFFFFFFF)
                                    Default
                                        alphasettext("placeposition2", ((Str (player2\Field38 + $01)) + "th"), $FFFFFFFF)
                                        alphasettext("position2", ((Str (player2\Field38 + $01)) + "th"), $FFFFFFFF)
                                End Select
                                alphashow("placeposition2")
                            EndIf
                        EndIf
                    EndIf
                Case $05
                    If (MilliSecs() > gameendtimer) Then
                        mapdelete()
                        alphahide("placeposition")
                        alphahide("placeposition1")
                        alphahide("placeposition2")
                        gameupdatescoreboards()
                        alphamenuset("Raceover")
                        gameevent = $06
                        FlushKeys()
                        FlushJoy()
                    EndIf
                Case $06
                    If (menunumberplayers = $00) Then
                        local20 = (KeyHit(playerkey($00, $04)) Or JoyHit($01, player1\Field3))
                    Else
                        local20 = (((KeyHit(playerkey($00, $04)) Or KeyHit(playerkey($01, $04))) Or JoyHit($01, player1\Field3)) Or JoyHit($01, player2\Field3))
                    EndIf
                    If (local20 = $01) Then
                        If (gamerace = (First gamerace)) Then
                            fadenew($01, $00, $00, $00)
                        Else
                            alphamenuset("Score")
                            gameevent = $07
                            FlushKeys()
                            FlushJoy()
                        EndIf
                    EndIf
                Case $07
                    If (menunumberplayers = $00) Then
                        local20 = (KeyHit(playerkey($00, $04)) Or JoyHit($01, player1\Field3))
                    Else
                        local20 = (((KeyHit(playerkey($00, $04)) Or KeyHit(playerkey($01, $04))) Or JoyHit($01, player1\Field3)) Or JoyHit($01, player2\Field3))
                    EndIf
                    If (local20 = $01) Then
                        fadenew($01, $00, $00, $00)
                    EndIf
                Case $FFFFFFF6
                    If (menunumberplayers = $00) Then
                        local20 = (KeyHit(playerkey($00, $04)) Or JoyHit($01, player1\Field3))
                    Else
                        local20 = (((KeyHit(playerkey($00, $04)) Or KeyHit(playerkey($01, $04))) Or JoyHit($01, player1\Field3)) Or JoyHit($01, player2\Field3))
                    EndIf
                    If (local20 = $01) Then
                        If (menunumberplayers = $00) Then
                            alphamenuset("Main1")
                        Else
                            alphamenuset("Main2")
                        EndIf
                        gameevent = $00
                    EndIf
                Case $FFFFFFF5
                    local21 = alphagetreleased($00)
                    Select local21
                        Case "quitgame"
                            fadenew($01, $00, $00, $00)
                            local23 = $01
                        Case "quitback"
                            alphamenuset(gameeventmenuremember)
                            gameevent = gameeventremember
                            alphapointerhide()
                    End Select
            End Select
            If (gameevent <> $FFFFFFF5) Then
                If (KeyDown($01) <> 0) Then
                    gameeventmenuremember = alphamenuget($00)
                    alphamenuset("Quit")
                    gameeventremember = gameevent
                    gameevent = $FFFFFFF5
                    alphapointershow()
                EndIf
            EndIf
            Repeat
                local24 = (MilliSecs() - local12)
            Until (local24 <> 0)
            local25 = (local24 / local11)
            local26 = ((Float (local24 Mod local11)) / (Float local11))
            For local27 = $01 To local25 Step $01
                If (local27 = local25) Then
                    CaptureWorld()
                EndIf
                local12 = (local12 + local11)
                gameupdate()
                UpdateWorld(1.0)
            Next
            If (menunumberplayers = $00) Then
                emitterrender(gamecamera)
                RenderWorld(local26)
                fadeupdate()
            Else
                If (player2\Field45 = $00) Then
                    worldmaketrans(1.0)
                Else
                    worldmaketrans(0.15)
                EndIf
                ShowEntity(gamecamera2)
                HideEntity(gamecamera)
                worldupdatesky(gamecamera2)
                emitterrender(gamecamera2)
                RenderWorld(1.0)
                If (player1\Field45 = $00) Then
                    worldmaketrans(1.0)
                Else
                    worldmaketrans(0.15)
                EndIf
                ShowEntity(gamecamera)
                HideEntity(gamecamera2)
                emitterrender(gamecamera)
                worldupdatesky(gamecamera)
                RenderWorld(local26)
                fadeupdate()
            EndIf
            Flip($00)
        Until (fadecomplete = $02)
        If (local23 = $01) Then
            Exit
        EndIf
        Select gametype
            Case $00
                gamerace = (After gamerace)
                If (gamerace = Null) Then
                    local29 = (First player)
                    local30 = (After local29)
                    local31 = (After local30)
                    local32 = local29\Field0
                    local33 = local29\Field1
                    local34 = local30\Field1
                    local35 = local31\Field1
                    gamedelete()
                    winnernew(local32, local33, local34, local35)
                    Exit
                EndIf
            Case $01
                gamerace = (After gamerace)
                If (gamerace = Null) Then
                    local29 = (First player)
                    local30 = (After local29)
                    local31 = (After local30)
                    local32 = local29\Field0
                    local33 = local29\Field1
                    local34 = local30\Field1
                    local35 = local31\Field1
                    gamedelete()
                    winnernew(local32, local33, local34, local35)
                    Exit
                EndIf
        End Select
    Forever
    alphaclear()
    gamedelete()
    Return $00
End Function

Function gameracedelete%(arg0.gamerace)
    Delete arg0
    Return $00
End Function

Function gameracenew.gamerace(arg0$, arg1%)
    Local local0.gamerace
    local0 = (New gamerace)
    local0\Field0 = arg0
    local0\Field1 = arg1
    Return local0
    Return Null
End Function

Function gameupdate%()
    Local local0%
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5%
    Local local6#
    Local local7#
    Local local8#
    Local local9#
    Local local10%
    If ((((player1\Field2 > $00) And (gameevent <> $FFFFFFF6)) And (gameevent <> $FFFFFFF5)) <> 0) Then
        tformpoint(0.0, 5.0, -7.0, player1\Field4, $00)
        local0 = linepick(tformedx(), 500.0, tformedz(), 0.0, -510.0, 0.0, 0.0)
        local1 = (pickedy() + 5.0)
        If (tformedy() > local1) Then
            local1 = tformedy()
        EndIf
        local2 = ((tformedx() - entityx(gamecamera, $00)) * 0.2)
        local3 = ((local1 - entityy(gamecamera, $00)) * 0.2)
        local4 = ((tformedz() - entityz(gamecamera, $00)) * 0.2)
        translateentity(gamecamera, local2, local3, local4, $00)
        tformpoint(0.0, 5.0, -4.0, player1\Field4, $00)
        local2 = ((tformedx() - entityx(gamecamerapivot, $00)) * 0.3)
        local3 = ((tformedy() - entityy(gamecamerapivot, $00)) * 0.3)
        local4 = ((tformedz() - entityz(gamecamerapivot, $00)) * 0.3)
        translateentity(gamecamerapivot, local2, local3, local4, $00)
        editorpoint(gamecamera, entityx(gamecamerapivot, $00), entityy(gamecamerapivot, $00), entityz(gamecamerapivot, $00))
    Else
        local5 = (millisecs() / $14)
        local6 = ((sin((Float (millisecs() / $0A))) * 10.0) + 20.0)
        local7 = (entityx(player1\Field4, $00) + (sin((Float local5)) * local6))
        local8 = (entityy(player1\Field4, $00) + 5.0)
        local9 = (entityz(player1\Field4, $00) + (cos((Float local5)) * local6))
        local0 = linepick(local7, 500.0, local9, 0.0, -510.0, 0.0, 0.0)
        local1 = (pickedy() + 8.0)
        If (local8 > local1) Then
            local1 = local8
        EndIf
        local2 = ((local7 - entityx(gamecamera, $00)) * 0.2)
        local3 = ((local1 - entityy(gamecamera, $00)) * 0.2)
        local4 = ((local9 - entityz(gamecamera, $00)) * 0.2)
        translateentity(gamecamera, local2, local3, local4, $00)
        tformpoint(0.0, 4.0, 0.0, player1\Field4, $00)
        local2 = ((tformedx() - entityx(gamecamerapivot, $00)) * 0.9)
        local3 = ((tformedy() - entityy(gamecamerapivot, $00)) * 0.9)
        local4 = ((tformedz() - entityz(gamecamerapivot, $00)) * 0.9)
        translateentity(gamecamerapivot, local2, local3, local4, $00)
        pointentity(gamecamera, gamecamerapivot, 0.0)
    EndIf
    If (menunumberplayers = $01) Then
        If ((((player2\Field2 > $00) And (gameevent <> $FFFFFFF6)) And (gameevent <> $FFFFFFF5)) <> 0) Then
            tformpoint(0.0, 5.0, -7.0, player2\Field4, $00)
            local0 = linepick(tformedx(), 500.0, tformedz(), 0.0, -510.0, 0.0, 0.0)
            local1 = (pickedy() + 5.0)
            If (tformedy() > local1) Then
                local1 = tformedy()
            EndIf
            local2 = ((tformedx() - entityx(gamecamera2, $00)) * 0.2)
            local3 = ((local1 - entityy(gamecamera2, $00)) * 0.2)
            local4 = ((tformedz() - entityz(gamecamera2, $00)) * 0.2)
            translateentity(gamecamera2, local2, local3, local4, $00)
            tformpoint(0.0, 5.0, -4.0, player2\Field4, $00)
            local2 = ((tformedx() - entityx(gamecamerapivot2, $00)) * 0.3)
            local3 = ((tformedy() - entityy(gamecamerapivot2, $00)) * 0.3)
            local4 = ((tformedz() - entityz(gamecamerapivot2, $00)) * 0.3)
            translateentity(gamecamerapivot2, local2, local3, local4, $00)
            editorpoint(gamecamera2, entityx(gamecamerapivot2, $00), entityy(gamecamerapivot2, $00), entityz(gamecamerapivot2, $00))
        Else
            local10 = (millisecs() / $14)
            local6 = ((sin((Float (millisecs() / $0A))) * 10.0) + 20.0)
            local7 = (entityx(player2\Field4, $00) + (sin((Float local10)) * local6))
            local8 = (entityy(player2\Field4, $00) + 5.0)
            local9 = (entityz(player2\Field4, $00) + (cos((Float local10)) * local6))
            local0 = linepick(local7, 500.0, local9, 0.0, -510.0, 0.0, 0.0)
            local1 = (pickedy() + 8.0)
            If (local8 > local1) Then
                local1 = local8
            EndIf
            local2 = ((local7 - entityx(gamecamera2, $00)) * 0.2)
            local3 = ((local1 - entityy(gamecamera2, $00)) * 0.2)
            local4 = ((local9 - entityz(gamecamera2, $00)) * 0.2)
            translateentity(gamecamera2, local2, local3, local4, $00)
            tformpoint(0.0, 4.0, 0.0, player2\Field4, $00)
            local2 = ((tformedx() - entityx(gamecamerapivot2, $00)) * 0.9)
            local3 = ((tformedy() - entityy(gamecamerapivot2, $00)) * 0.9)
            local4 = ((tformedz() - entityz(gamecamerapivot2, $00)) * 0.9)
            translateentity(gamecamerapivot2, local2, local3, local4, $00)
            pointentity(gamecamera2, gamecamerapivot2, 0.0)
        EndIf
    EndIf
    If (gameevent <> $FFFFFFF5) Then
        playerupdate()
    EndIf
    worldupdate()
    powerupupdate()
    weaponupdate()
    emitterupdate()
    worldupdatesky(gamecamera)
    Return $00
End Function

Function gameupdatescoreboards%()
    Local local0%
    Local local1.player
    Local local2$
    Local local3%
    Local local5.player
    Local local6%
    Local local7.player
    Local local8.player
    local0 = $00
    For local1 = Each player
        local0 = (local0 + $01)
    Next
    local2 = ""
    For local3 = $01 To local0 Step $01
        Select local3
            Case $01
                local2 = (local2 + "1st|")
            Case $02
                local2 = (local2 + "2nd|")
            Case $03
                local2 = (local2 + "3nd|")
            Default
                local2 = ((local2 + (Str local3)) + "th|")
        End Select
    Next
    alphasetvalue("raceoverpos", "0", left(local2, (len(local2) - $01)))
    alphasetvalue("scorepos", "0", left(local2, (len(local2) - $01)))
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + local1\Field0) + "|")
    Next
    alphasetvalue("raceovername", "0", left(local2, (len(local2) - $01)))
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + (Chr (local1\Field1 + 65))) + "|")
    Next
    alphasetvalue("raceoverheads", "0", left(local2, (len(local2) - $01)))
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + (Str local1\Field43)) + "|")
    Next
    alphasetvalue("raceoverscore", "0", left(local2, (len(local2) - $01)))
    local5 = (First player)
    local6 = $01
    While (local6 <> 0)
        local6 = $00
        local7 = (Last player)
        While (local7 <> local5)
            local8 = (Before local7)
            If (local8 = Null) Then
                Exit
            EndIf
            If (local7\Field44 > local8\Field44) Then
                Insert local8 After local7
                local6 = $01
            Else
                local7 = local8
            EndIf
        Wend
        local5 = (After local7)
    Wend
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + local1\Field0) + "|")
    Next
    alphasetvalue("scorename", "0", left(local2, (len(local2) - $01)))
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + (Chr (local1\Field1 + 65))) + "|")
    Next
    alphasetvalue("scoreheads", "0", left(local2, (len(local2) - $01)))
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + (Str local1\Field44)) + "|")
    Next
    alphasetvalue("scorescore", "0", left(local2, (len(local2) - $01)))
    Return $00
End Function

Function gameupdatescores%()
    Local local0.player
    Local local1.player
    Local local2.player
    Local local3%
    Local local4.player
    Local local5.player
    Local local6%
    local0 = Null
    For local1 = Each player
        If (local1\Field42 = $00) Then
            local0 = local1
            Exit
        EndIf
    Next
    If (local0 <> Null) Then
        local0 = (Before local0)
        If (local0 = Null) Then
            local0 = (First player)
        EndIf
        For local1 = Each player
            If (local1\Field42 = $00) Then
                local1\Field42 = (local0\Field42 + ((local1\Field38 + $01) * $0A))
            EndIf
        Next
    EndIf
    local2 = (First player)
    local3 = $01
    While (local3 <> 0)
        local3 = $00
        local4 = (Last player)
        While (local4 <> local2)
            local5 = (Before local4)
            If (local5 = Null) Then
                Exit
            EndIf
            If (local4\Field42 < local5\Field42) Then
                Insert local5 After local4
                local3 = $01
            Else
                local4 = local5
            EndIf
        Wend
        local2 = (After local4)
    Wend
    local6 = $00
    For local1 = Each player
        local1\Field38 = local6
        local6 = (local6 + $01)
    Next
    For local1 = Each player
        Select local1\Field38
            Case $00
                local1\Field43 = $0E
            Case $01
                local1\Field43 = $0A
            Case $02
                local1\Field43 = $08
            Case $03
                local1\Field43 = $05
            Case $04
                local1\Field43 = $04
            Case $05
                local1\Field43 = $02
            Case $06
                local1\Field43 = $01
            Default
                local1\Field43 = $00
        End Select
        local1\Field44 = (local1\Field44 + local1\Field43)
    Next
    Return $00
End Function
