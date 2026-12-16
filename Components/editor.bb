Dialect "secure"

Global editorcamera%
Global editorcamerapivot%
Global editorground%
Global editorgroundbrush%
Global editorgroundtexture%
Global editorloadsave%
Global editorskytexture%
Global editortracklighttexture%
Global editortracklighttype%

Function editordelete%()
    loadingscreen()
    If (editorcamera <> $00) Then
        freeentity(editorcamera)
        editorcamera = $00
    EndIf
    If (editorcamerapivot <> $00) Then
        freeentity(editorcamerapivot)
        editorcamerapivot = $00
    EndIf
    If (editorskytexture <> $00) Then
        freetexture(editorskytexture)
        editorskytexture = $00
    EndIf
    If (editorgroundtexture <> $00) Then
        freetexture(editorgroundtexture)
        editorgroundtexture = $00
    EndIf
    If (editorground <> $00) Then
        freeentity(editorground)
        editorground = $00
    EndIf
    If (editorgroundbrush <> $00) Then
        freebrush(editorgroundbrush)
        editorgroundbrush = $00
    EndIf
    worlddelete()
    powerupdeleteall()
    powerupclear()
    trackclear()
    objectdeleteall()
    objectclear()
    alphaclear()
    lightdeleteall()
    lightclear()
    emittersystemclear()
    Return $00
End Function

Function editornew%()
    Local local0%
    Local local1%
    Local local2%
    Local local3%
    Local local4%
    Local local5%
    Local local6.alphagadget
    Local local7%
    Local local8%
    Local local9%
    Local local10%
    Local local11%
    Local local12%
    Local local13%
    Local local14%
    Local local15.alphagadget
    Local local16$
    Local local17$
    Local local18$
    Local local19$
    Local local20$
    Local local22%
    Local local24.bezier
    Local local25%
    Local local26%
    Local local27%
    Local local28%
    Local local29%
    Local local30$
    Local local31%
    Local local33%
    Local local34.bezier
    Local local35%
    Local local36#
    Local local37#
    Local local38#
    Local local39#
    Local local40#
    Local local41#
    Local local43%
    Local local45%
    Local local46#
    Local local47#
    Local local48%
    Local local49%
    Local local50#
    Local brush_diameter#
    Local brush_radius#
    Local local54%
    Local local55%
    Local local56#
    Local local57#
    Local local58#
    Local local59%
    Local local61.bezier
    Local local62#
    Local local63#
    Local local64#
    Local local65#
    Local local66#
    Local local67#
    Local local68#
    Local local69.obj
    Local local70#
    editordelete()
    editortracklighttype = $FFFFFFFF
    editorground = CreateMesh($00)
    editorgroundbrush = LoadBrush("Gfx\editorground.png", $09, 1.0, 1.0)
    local0 = CreateSurface(editorground, editorgroundbrush)
    local1 = AddVertex(local0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0)
    AddVertex(local0, 1024.0, 0.0, 0.0, 32.0, 0.0, 1.0)
    AddVertex(local0, 1024.0, 0.0, 1024.0, 32.0, 32.0, 1.0)
    AddVertex(local0, 0.0, 0.0, 1024.0, 0.0, 32.0, 1.0)
    AddTriangle(local0, local1, (local1 + $02), (local1 + $01))
    AddTriangle(local0, local1, (local1 + $03), (local1 + $02))
    UpdateNormals(editorground)
    EntityAlpha(editorground, 0.0)
    editorgroundtexture = GetBrushTexture(editorgroundbrush, $00)
    ScaleTexture(editorgroundtexture, 8.0, 8.0)
    objectinit()
    xpos = 512.0
    zpos = 512.0
    zoom = 30.0
    editorcamerapivot = CreatePivot($00)
    editorcamera = CreateCamera(editorcamerapivot)
    CameraRange(editorcamera, 1.0, 4096.0)
    PositionEntity(editorcamera, 0.0, 0.0, (- zoom), $00)
    alphainit(-4096,-4096,-4096)
    menuhandle = alphaguiload("Gfx\Editor.gui", $00, $00, $00, $00)
    local2 = alphaguiload("Gfx\ToolTip.gui", $00, $00, $00, $00)
    alphapointer("Gfx\pointer.png", $33, 1.0, 1.0)
    local3 = $00
    local4 = $00
    While (((local5 <= maxobjects) And (local4 < $0A)) <> 0)
        local6 = alphagethandle(("objectimage" + (Str local4)))
        If ((local3 + local4) <= maxobjects) Then
            If (objectpreview((local3 + local4)) <> $00) Then
                EntityTexture(local6\e[$00], objectpreview((local3 + local4)), $00, $00)
            EndIf
        EndIf
        local4 = (local4 + $01)
    Wend
    menufile = ""
    rotx = 45.0
    roty = 45.0
    zoom = 300.0
    xpos = 512.0
    zpos = 512.0
    RotateEntity(editorcamerapivot, rotx, roty, 0.0, $00)
    PositionEntity(editorcamera, 0.0, 0.0, (- zoom), $00)
    PositionEntity(editorcamerapivot, xpos, 0.0, zpos, $00)
    local7 = $00
    local8 = $00
    local6 = alphagethandle("skyimage")
    If (editorskytexture <> $00) Then
        FreeTexture(editorskytexture)
        editorskytexture = $00
    EndIf
    editorskytexture = LoadTexture((("Gfx\sky" + (Str local9)) + ".png"), $01)
    EntityTexture(local6\e[$00], editorskytexture, $00, $00)
    local10 = $01
    local11 = $00
    local12 = $00
    local13 = $01
    emittersysteminit()
    worldnew($03, $00, $00)
    lightinit()
    powerupinit()
    trackinit()
    trackresetnew()
    editorupdateimages()
    local6 = alphagethandle("poweruptypeimage")
    If (poweruptexturegui(local14) <> $00) Then
        EntityTexture(local6\e[$00], poweruptexturegui(local14), $00, $00)
    EndIf
    FlushKeys()
    local15 = alphagethandle("tooltip")
    fadenew($00, $00, $00, $00)
    Repeat
        alphagui()
        local16 = alphamenuget($00)
        local17 = alphagetpressed($00)
        local18 = alphagetreleased($00)
        local19 = alphagettouched($00)
        If (local19 <> local20) Then
            alphasettext("description", languagefindtext(local19), $FFFFFFFF)
            alphamove("tooltip", MouseX(), MouseY())
            alphasettext("tooltip", languagefindtext(local19), $FFFFFFFF)
            If (local15\f <> $00) Then
                EntityOrder(local15\f, $FFFFFE0C)
            EndIf
        EndIf
        local20 = local19
        Select local16
            Case "Front"
                For local22 = $00 To $05 Step $01
                    If (local18 = ("button" + (Str local22))) Then
                        local7 = local22
                        Select local7
                            Case $00
                            Case $01
                            Case $02
                                EntityPickMode(track, $00, $01)
                                EntityPickMode(worldterrain, $02, $01)
                            Case $03
                                EntityPickMode(track, $00, $01)
                                EntityPickMode(worldterrain, $02, $01)
                                For local24 = Each bezier
                                    For local25 = $00 To $03 Step $01
                                        ShowEntity(local24\h[local25])
                                    Next
                                    For local25 = 0 To 1
                                        ShowEntity(local24\hl[local25])
                                    Next
                                Next
                                tracklighttype = $FFFFFFFF
                                trackupdate()
                                EntityTexture(worldterrain, editorgroundtexture, $00, $00)
                                EntityPickMode(worldterrain, $00, $01)
                            Case $04
                                EntityPickMode(track, $00, $01)
                                EntityPickMode(worldterrain, $02, $01)
                            Case $05
                                EntityPickMode(track, $02, $01)
                                EntityPickMode(worldterrain, $00, $01)
                        End Select
                        If (local7 <> $03) Then
                            For local24 = Each bezier
                                For local25 = $00 To $03 Step $01
                                    HideEntity(local24\h[local25])
                                Next
                                For local25 = 0 To 1
                                    HideEntity(local24\hl[local25])
                                Next
                            Next
                            If (local26 = $03) Then
                                tracklighttype = editortracklighttype
                                trackupdate()
                            EndIf
                            EntityTexture(worldterrain, worldgroundtexture, $00, $00)
                        EndIf
                        local26 = local7
                        For local27 = $00 To $05 Step $01
                            If (local27 = local22) Then
                                alphalayershow((Str local27))
                            Else
                                alphalayerhide((Str local27))
                            EndIf
                        Next
                    EndIf
                Next
                For local22 = $00 To $0B Step $01
                    If (local18 = ("object" + (Str local22))) Then
                        local12 = (local22 + local3)
                    EndIf
                Next
                local28 = (Int alphagetvalue("modify", $00))
                If (local18 = "pardown") Then
                    local13 = (local13 - $01)
                    If (local13 < $01) Then
                        local13 = $01
                    EndIf
                    alphasettext("par", (Str local13), $FFFFFFFF)
                EndIf
                If (local18 = "parup") Then
                    local13 = (local13 + $01)
                    If (local13 > $14) Then
                        local13 = $14
                    EndIf
                    alphasettext("par", (Str local13), $FFFFFFFF)
                EndIf
            Case "New"
                If (local18 = "new") Then
                    trackresetnew()
                    alphamenuset("Front")
                    menufile = ""
                EndIf
            Case "Loadsave"
                If (local18 = "file") Then
                    local29 = (Int alphagetvalue("file", $00))
                    menufile = alphagettext(menuallfiles, local29)
                    alphasetvalue("filename", menufile, "/*-!#?%&/()")
                EndIf
                menufile = alphagetvalue("filename", $00)
                If (local18 = "fileok") Then
                    local30 = (menufilepath + menufile)
                    If (editorloadsave = $00) Then
                        If (FileType(local30) = $01) Then
                            trackload(local30, $00)
                            For local24 = Each bezier
                                bezieraddto(local24)
                                For local25 = $00 To $03 Step $01
                                    HideEntity(local24\h[local25])
                                Next
                                For local25 = 0 To 1
                                    HideEntity(local24\hl[local25])
                                Next
                            Next
                            curbezier = (Last bezier)
                            alphamenuset("Front")
                            local10 = local31
                            local11 = $00
                            editorupdateimages()
                        EndIf
                    ElseIf (menufile <> "") Then
                        tracksave(local30)
                        alphamenuset("Front")
                    EndIf
                EndIf
            Case "Quit"
                If (local18 = "quiteditor") Then
                    fadenew($01, $00, $00, $00)
                EndIf
                If (KeyHit($01) > $00) Then
                    fadenew($01, $00, $00, $00)
                EndIf
        End Select
        Select local7
            Case $00
                If (local18 = "load") Then
                    menuupdatefile("Tracks\")
                    alphamenuset("Loadsave")
                    editorloadsave = $00
                EndIf
                If (local18 = "saveas") Then
                    menuupdatefile("Tracks\")
                    alphamenuset("Loadsave")
                    editorloadsave = $01
                    alphasetvalue("filename", "", "/*-!#?%&/()")
                EndIf
                If (local18 = "save") Then
                    If (menufile = "") Then
                        menuupdatefile("Tracks\")
                        alphamenuset("Loadsave")
                        editorloadsave = $01
                        alphasetvalue("filename", "", "/*-!#?%&/()")
                    Else
                        local30 = (menufilepath + menufile)
                        tracksave(local30)
                    EndIf
                EndIf
            Case $01
                If (local18 = "sky") Then
                    tracksky = (tracksky + $01)
                    If (tracksky > $07) Then
                        tracksky = $00
                    EndIf
                    local6 = alphagethandle("skyimage")
                    If (editorskytexture <> $00) Then
                        FreeTexture(editorskytexture)
                        editorskytexture = $00
                    EndIf
                    editorskytexture = LoadTexture((("Gfx\sky" + (Str tracksky)) + ".png"), $01)
                    If (editorskytexture <> $00) Then
                        EntityTexture(local6\e[$00], editorskytexture, $00, $00)
                    EndIf
                    worldnew(tracksky, trackground, $01)
                EndIf
                If (local18 = "trackground") Then
                    trackbrush = (trackbrush + $01)
                    If (trackbrush > $08) Then
                        trackbrush = $00
                    EndIf
                    trackloadtextures()
                    trackupdate()
                    local6 = alphagethandle("trackgroundimage")
                    If (tracktexture <> $00) Then
                        local33 = GetBrushTexture(tracktexture, $00)
                        If (local33 <> $00) Then
                            EntityTexture(local6\e[$00], local33, $00, $00)
                        EndIf
                    EndIf
                EndIf
                If (local18 = "trackwall") Then
                    trackbrushwall = (trackbrushwall + $01)
                    If (trackbrushwall > $04) Then
                        trackbrushwall = $00
                    EndIf
                    trackloadtextures()
                    trackupdate()
                    local6 = alphagethandle("trackwallimage")
                    If (trackwalltexture <> $00) Then
                        local33 = GetBrushTexture(trackwalltexture, $00)
                        If (local33 <> $00) Then
                            EntityTexture(local6\e[$00], local33, $00, $00)
                        EndIf
                    EndIf
                EndIf
                If (local18 = "tracklights") Then
                    tracklighttype = (tracklighttype + $01)
                    If (tracklighttype > $03) Then
                        tracklighttype = $FFFFFFFF
                    EndIf
                    editortracklighttype = tracklighttype
                    local6 = alphagethandle("tracklightsimage")
                    If (tracklighttype = $FFFFFFFF) Then
                        EntityBlend(local6\e[$00], $00)
                    Else
                        If (editortracklighttexture <> $00) Then
                            FreeTexture(editortracklighttexture)
                            editortracklighttexture = $00
                        EndIf
                        editortracklighttexture = LoadTexture((("Gfx\light" + (Str tracklighttype)) + ".png"), $01)
                        If (editortracklighttexture <> $00) Then
                            EntityTexture(local6\e[$00], editortracklighttexture, $00, $00)
                            EntityBlend(local6\e[$00], $01)
                        EndIf
                    EndIf
                    trackupdate()
                EndIf
            Case $02
                local8 = (Int alphagetvalue("brushdir", $00))
            Case $03
                If (local18 = "newpiece") Then
                    local34 = (Last bezier)
                    local35 = CreatePivot($00)
                    PositionEntity(local35, local34\px[1], 1.0, local34\pz[1], $00)
                    RotateEntity(local35, 0.0, tracklastangle, 0.0, $00)
                    TFormPoint(0.0, 0.0, 33.33, local35, $00)
                    local36 = TFormedX()
                    local37 = TFormedZ()
                    TFormPoint(0.0, 0.0, 100.0, local35, $00)
                    local38 = TFormedX()
                    local39 = TFormedZ()
                    TFormPoint(0.0, 0.0, 66.66, local35, $00)
                    local40 = TFormedX()
                    local41 = TFormedZ()
                    FreeEntity(local35)
                    curbezier = beziernew(local34\px[1], local34\pz[1], local36, local37, local38, local39, local40, local41)
                    bezierconnect()
                    trackupdate()
                EndIf
                If (local18 = "deletepiece") Then
                    If (curbezier <> Null) Then
                        If (curbezier <> (First bezier)) Then
                            bezierdelete(curbezier)
                            curbezier = (Last bezier)
                            bezierconnect()
                            trackupdate()
                        EndIf
                    EndIf
                EndIf
            Case $04
                If (local18 = "objectup") Then
                    local3 = (local3 - $02)
                    If (local3 < $00) Then
                        local3 = $00
                    EndIf
                    local4 = $00
                    While (((local4 <= maxobjects) And (local4 < $0A)) <> 0)
                        local6 = alphagethandle(("objectimage" + (Str local4)))
                        If ((local3 + local4) <= maxobjects) Then
                            If (objectpreview((local3 + local4)) <> $00) Then
                                EntityTexture(local6\e[$00], objectpreview((local3 + local4)), $00, $00)
                            EndIf
                        EndIf
                        local4 = (local4 + $01)
                    Wend
                ElseIf (local18 = "objectdown") Then
                    local3 = (local3 + $02)
                    If (local3 > (maxobjects - $09)) Then
                        local3 = (maxobjects - $09)
                    EndIf
                    If (local3 < $00) Then
                        local3 = $00
                    EndIf
                    local4 = $00
                    While (((local4 <= maxobjects) And (local4 < $0A)) <> 0)
                        local6 = alphagethandle(("objectimage" + (Str local4)))
                        If ((local3 + local4) <= maxobjects) Then
                            If (objectpreview((local3 + local4)) <> $00) Then
                                EntityTexture(local6\e[$00], objectpreview((local3 + local4)), $00, $00)
                            EndIf
                        EndIf
                        local4 = (local4 + $01)
                    Wend
                EndIf
            Case $05
                If (local18 = "poweruptype") Then
                    local14 = (local14 + $01)
                    If (local14 > powerupmax) Then
                        local14 = $00
                    EndIf
                    local6 = alphagethandle("poweruptypeimage")
                    If (poweruptexturegui(local14) <> $00) Then
                        EntityTexture(local6\e[$00], poweruptexturegui(local14), $00, $00)
                    EndIf
                    FlushMouse()
                EndIf
        End Select
        editorupdatecamera()
        worldupdate()
        worldupdatesky(editorcamera)
        If (local16 = "Front") Then
            If (((alphaguistate($00) = $01) Or (alphaguistate($00) = $02)) = 0) Then
                Select local7
                    Case $01
                    Case $02
                        If (MouseDown($01) <> 0) Then
                            local43 = $01
                            Select click
                                Case $00
                                    local45 = CameraPick(editorcamera, (Float MouseX()), (Float MouseY()))
                                    If (local45 = worldterrain) Then
                                        local46 = (PickedX() / 4.0)
                                        local47 = (PickedZ() / 4.0)
                                        local48 = MouseX()
                                        local49 = MouseY()
                                        local50 = TerrainHeight(worldterrain, (Int local46), (Int local47))
                                        Select local8
                                            Case $00
                                                click = $00
                                                brush_diameter = (((Float alphagetvalue("brushsize", $00)) * 10.0) + 5.0)
                                                brush_radius = (brush_diameter / 2.0)
                                                For local54 = (Int (local46 - brush_radius)) To (Int (local46 + brush_radius)) Step $01
                                                    For local55 = (Int (local47 - brush_radius)) To (Int (local47 + brush_radius)) Step $01
                                                        If (((((local54 >= $05) And (local54 <= $FA)) And (local55 >= $05)) And (local55 <= $FA)) <> 0) Then
                                                            local56 = ((Float local54) - local46)
                                                            local57 = ((Float local55) - local47)
                                                            local58 = Sqr(((local56 * local56) + (local57 * local57)))
                                                            If (brush_radius > local58) Then
                                                                worldheight(local54, local55) = (worldheight(local54, local55) - ((1.0 - (local58 / brush_radius)) / 60.0))
                                                                If (0.0 > worldheight(local54, local55)) Then
                                                                    worldheight(local54, local55) = 0.0
                                                                EndIf
                                                                If (1.0 < worldheight(local54, local55)) Then
                                                                    worldheight(local54, local55) = 1.0
                                                                EndIf
                                                                ModifyTerrain(worldterrain, local54, local55, worldheight(local54, local55), $01)
                                                            EndIf
                                                        EndIf
                                                    Next
                                                Next
                                            Case $01
                                                click = $00
                                                brush_diameter = (((Float alphagetvalue("brushsize", $00)) * 10.0) + 5.0)
                                                brush_radius = (brush_diameter / 2.0)
                                                For local54 = (Int (local46 - brush_radius)) To (Int (local46 + brush_radius)) Step $01
                                                    For local55 = (Int (local47 - brush_radius)) To (Int (local47 + brush_radius)) Step $01
                                                        If (((((local54 >= $05) And (local54 <= $FA)) And (local55 >= $05)) And (local55 <= $FA)) <> 0) Then
                                                            local56 = ((Float local54) - local46)
                                                            local57 = ((Float local55) - local47)
                                                            local58 = Sqr(((local56 * local56) + (local57 * local57)))
                                                            If (brush_radius > local58) Then
                                                                worldheight(local54, local55) = (((1.0 - (local58 / brush_radius)) / 60.0) + worldheight(local54, local55))
                                                                If (0.0 > worldheight(local54, local55)) Then
                                                                    worldheight(local54, local55) = 0.0
                                                                EndIf
                                                                If (1.0 < worldheight(local54, local55)) Then
                                                                    worldheight(local54, local55) = 1.0
                                                                EndIf
                                                                ModifyTerrain(worldterrain, local54, local55, worldheight(local54, local55), $01)
                                                            EndIf
                                                        EndIf
                                                    Next
                                                Next
                                            Case $02
                                                click = $01
                                        End Select
                                    EndIf
                                Case $01
                                    local45 = CameraPick(editorcamera, (Float MouseX()), (Float MouseY()))
                                    If (local45 = worldterrain) Then
                                        local46 = (PickedX() / 4.0)
                                        local47 = (PickedZ() / 4.0)
                                        local48 = MouseX()
                                        local49 = MouseY()
                                        brush_diameter = (((Float alphagetvalue("brushsize", $00)) * 10.0) + 5.0)
                                        brush_radius = (brush_diameter / 2.0)
                                        For local54 = (Int (local46 - brush_radius)) To (Int (local46 + brush_radius)) Step $01
                                            For local55 = (Int (local47 - brush_radius)) To (Int (local47 + brush_radius)) Step $01
                                                If (((((local54 >= $05) And (local54 <= $FA)) And (local55 >= $05)) And (local55 <= $FA)) <> 0) Then
                                                    local56 = ((Float local54) - local46)
                                                    local57 = ((Float local55) - local47)
                                                    local58 = Sqr(((local56 * local56) + (local57 * local57)))
                                                    If (brush_radius > local58) Then
                                                        If (local50 > worldheight(local54, local55)) Then
                                                            worldheight(local54, local55) = (((1.0 - (local58 / brush_radius)) / 60.0) + worldheight(local54, local55))
                                                            If (local50 < worldheight(local54, local55)) Then
                                                                worldheight(local54, local55) = local50
                                                            EndIf
                                                        Else
                                                            worldheight(local54, local55) = (worldheight(local54, local55) - ((1.0 - (local58 / brush_radius)) / 60.0))
                                                            If (local50 > worldheight(local54, local55)) Then
                                                                worldheight(local54, local55) = local50
                                                            EndIf
                                                        EndIf
                                                        If (0.0 > worldheight(local54, local55)) Then
                                                            worldheight(local54, local55) = 0.0
                                                        EndIf
                                                        If (1.0 < worldheight(local54, local55)) Then
                                                            worldheight(local54, local55) = 1.0
                                                        EndIf
                                                        ModifyTerrain(worldterrain, local54, local55, worldheight(local54, local55), $01)
                                                    EndIf
                                                EndIf
                                            Next
                                        Next
                                    EndIf
                            End Select
                        EndIf
                        If (((MouseDown($01) = $00) And (click = $01)) <> 0) Then
                            click = $00
                        EndIf
                        If (((MouseDown($01) = $00) And (local43 = $01)) <> 0) Then
                            trackupdate()
                            objectreposition()
                            EntityPickMode(track, $02, $01)
                            powerupreposition()
                            EntityPickMode(track, $00, $01)
                            local43 = $00
                        EndIf
                    Case $03
                        If (MouseDown($01) <> 0) Then
                            Select local59
                                Case $00
                                    local61 = bezierselect(editorcamera, MouseX(), MouseY())
                                    If (local61 <> Null) Then
                                        curbezier = local61
                                        local59 = $01
                                        For local24 = Each bezier
                                            For local22 = $00 To $03 Step $01
                                                EntityPickMode(local24\h[local22], $00, $01)
                                            Next
                                        Next
                                        EntityPickMode(track, $00, $01)
                                        EntityPickMode(worldterrain, $02, $01)
                                    EndIf
                                Case $01
                                    local35 = CameraPick(editorcamera, (Float MouseX()), (Float MouseY()))
                                    If (local35 = worldterrain) Then
                                        local62 = curbezier\px[curbezierpoint]
                                        local63 = curbezier\py[curbezierpoint]
                                        local64 = curbezier\pz[curbezierpoint]
                                        local65 = PickedX()
                                        local66 = PickedY()
                                        local67 = PickedZ()
                                        local24 = (First bezier)
                                        local56 = (local24\px[$00] - local65)
                                        local68 = (local24\py[$00] - local66)
                                        local57 = (local24\pz[$00] - local67)
                                        local58 = Sqr((((local56 * local56) + (local68 * local68)) + (local57 * local57)))
                                        If (((10.0 > local58) And (curbezier <> local24)) <> 0) Then
                                            local65 = local24\px[$00]
                                            local66 = local24\py[$00]
                                            local67 = local24\pz[$00]
                                        EndIf
                                        local24 = (Last bezier)
                                        local56 = (local24\px[$01] - local65)
                                        local68 = (local24\py[$01] - local66)
                                        local57 = (local24\pz[$01] - local67)
                                        local58 = Sqr((((local56 * local56) + (local68 * local68)) + (local57 * local57)))
                                        If (((10.0 > local58) And (curbezier <> local24)) <> 0) Then
                                            local65 = local24\px[$01]
                                            local66 = local24\py[$01]
                                            local67 = local24\pz[$01]
                                        EndIf
                                        beziermovepoint(curbezier, curbezierpoint, local65, local66, local67)
                                        bezierupdate(curbezier, curbezier)
                                        trackupdate()
                                        If (temptrackvar <> $00) Then
                                            curbezier\px[curbezierpoint] = local62
                                            curbezier\py[curbezierpoint] = local63
                                            curbezier\pz[curbezierpoint] = local64
                                            bezierupdate(curbezier, curbezier)
                                            trackupdate()
                                        EndIf
                                    EndIf
                            End Select
                        EndIf
                        If (local59 > $00) Then
                            If (MouseDown($01) = $00) Then
                                local59 = $00
                                For local24 = Each bezier
                                    For local22 = $00 To $03 Step $01
                                        EntityPickMode(local24\h[local22], $02, $01)
                                    Next
                                Next
                                EntityPickMode(track, $02, $01)
                                objectreposition()
                                powerupreposition()
                                local43 = $00
                                EntityPickMode(track, $00, $01)
                                EntityPickMode(worldterrain, $00, $01)
                            EndIf
                        EndIf
                    Case $04
                        If (MouseDown($01) <> 0) Then
                            EntityPickMode(track, $02, $01)
                            local69 = objectselect(editorcamera, MouseX(), MouseY())
                            If (local69 = Null) Then
                                local45 = CameraPick(editorcamera, (Float MouseX()), (Float MouseY()))
                                If (((local45 <> $00) And (local45 <> track)) <> 0) Then
                                    local65 = PickedX()
                                    local66 = PickedY()
                                    local67 = PickedZ()
                                    local70 = 10.0
                                    If (-10.0 < local66) Then
                                        If (objectcanplace(local65, local66, local67) = $01) Then
                                            curobject = objectnew(local12, local65, local66, local67, local70, $04)
                                        EndIf
                                    EndIf
                                EndIf
                            Else
                                curobject = local69
                            EndIf
                            EntityPickMode(track, $00, $01)
                        EndIf
                        If (curobject <> Null) Then
                            If (KeyDown($D3) <> 0) Then
                                objectdelete(curobject, $01)
                                HideEntity(objselectcube)
                                curobject = Null
                            EndIf
                        EndIf
                    Case $05
                        If (MouseHit($01) <> 0) Then
                            EntityPickMode(track, $02, $01)
                            local45 = CameraPick(editorcamera, (Float MouseX()), (Float MouseY()))
                            If (local45 = track) Then
                                curpowerup = powerupselect(editorcamera, MouseX(), MouseY())
                                If (curpowerup = Null) Then
                                    curpowerup = powerupnew(local14, PickedX(), PickedY(), PickedZ(), $01)
                                EndIf
                            EndIf
                            EntityPickMode(track, $00, $01)
                        EndIf
                        If (curpowerup <> Null) Then
                            If (KeyDown($D3) <> 0) Then
                                powerupdelete(curpowerup)
                                HideEntity(powerupselectcube)
                                curpowerup = Null
                            EndIf
                        EndIf
                End Select
            EndIf
        EndIf
        If (KeyHit($01) > $00) Then
            alphamenuset("Quit")
        EndIf
        powerupupdate()
        RenderWorld(1.0)
        fadeupdate()
        Flip($01)
    Until (fadecomplete = $02)
    editordelete()
    Return $00
End Function

Function editorpoint%(arg0%, arg1#, arg2#, arg3#)
    Local local0#
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    local0 = (entityx(arg0, $00) - arg1)
    local1 = (entityy(arg0, $00) - arg2)
    local2 = (entityz(arg0, $00) - arg3)
    local3 = sqr(((local0 * local0) + (local2 * local2)))
    local4 = atan2(local1, local3)
    local5 = atan2(local0, (- local2))
    rotateentity(arg0, local4, local5, entityroll(arg0, $00), $00)
    Return $00
End Function

Function editorupdatecamera%()
    Local local0#
    Local local1#
    Local local2#

	Local cam_speed#
	cam_speed = 10.0 * (zoom / 1220.0)
	
	Local cam_move_x#
	Local cam_move_y#
	cam_move_x = 0
	cam_move_y = 0
	
	Local mouse_border# = 150
	
	If (KeyDown($CB)) cam_move_x = -1
	If (KeyDown($CD)) cam_move_x =  1
	If (KeyDown($D0)) cam_move_y =  1
	If (KeyDown($C8)) cam_move_y = -1
	
	If (MouseX() < mouse_border) cam_move_x = cam_move_x - (1 - (MouseX() / mouse_border))
	If (MouseY() < mouse_border) cam_move_y = cam_move_y - (1 - (MouseY() / mouse_border))
	If (MouseX() > GraphicsWidth () - mouse_border - 1) cam_move_x = cam_move_x + ((MouseX() - GraphicsWidth () + mouse_border + 1) / mouse_border)
	If (MouseY() > GraphicsHeight() - mouse_border - 1) cam_move_y = cam_move_y + ((MouseY() - GraphicsHeight() + mouse_border + 1) / mouse_border)
	
	TFormVector(cam_speed*cam_move_x, 0.0, -cam_speed*cam_move_y, editorcamerapivot, $00)
	xpos = (xpos + TFormedX())
	zpos = (zpos + TFormedZ())

    If (0.0 > xpos) Then
        xpos = 0.0
    EndIf
    If (0.0 > zpos) Then
        zpos = 0.0
    EndIf
    If (1023.0 < xpos) Then
        xpos = 1023.0
    EndIf
    If (1023.0 < zpos) Then
        zpos = 1023.0
    EndIf

    local0 = ((xpos - entityx(editorcamerapivot, $00)) * 0.1)
    local1 = ((((terrainheight(worldterrain, (Int (xpos / 4.0)), (Int (zpos / 4.0))) * 128.0) + -32.0) - entityy(editorcamerapivot, $00)) * 0.1)
    local2 = ((zpos - entityz(editorcamerapivot, $00)) * 0.1)
    translateentity(editorcamerapivot, local0, local1, local2, $00)
    speedz = mousez()
    If ((speedz - lastz) < $00) Then
        zoom = (zoom + 10.0)
        If (1220.0 < zoom) Then
            zoom = 1220.0
        EndIf
        positionentity(editorcamera, 0.0, 0.0, (- zoom), $00)
    ElseIf ((speedz - lastz) > $00) Then
        zoom = (zoom - 10.0)
        If (50.0 > zoom) Then
            zoom = 50.0
        EndIf
        positionentity(editorcamera, 0.0, 0.0, (- zoom), $00)
    EndIf
    lastz = speedz
    If ((mousedown($02) And (clickrot = $00)) <> 0) Then
        clickrot = $01
        clickx = mousex()
        clicky = mousey()
        movemouse(clickx, clicky)
    EndIf
    If ((mousedown($02) And (clickrot = $01)) <> 0) Then
        rotx = (rotx + (Float (mouseyspeed() Sar $02)))
        roty = (roty - (Float (mousexspeed() Sar $02)))
        rotateentity(editorcamerapivot, rotx, roty, 0.0, $00)
        movemouse(clickx, clicky)
    EndIf
    If (((mousedown($02) = $00) And (clickrot = $01)) <> 0) Then
        clickrot = $00
    EndIf
    Return $00
End Function

Function editorupdateimages%()
    Local local0.alphagadget
    Local local1%
    local0 = alphagethandle("trackgroundimage")
    If (tracktexture <> $00) Then
        local1 = GetBrushTexture(tracktexture, $00)
        If (local1 <> $00) Then
            EntityTexture(local0\e[$00], local1, $00, $00)
        EndIf
    EndIf
    local0 = alphagethandle("trackwallimage")
    If (trackwalltexture <> $00) Then
        local1 = GetBrushTexture(trackwalltexture, $00)
        If (local1 <> $00) Then
            EntityTexture(local0\e[$00], local1, $00, $00)
        EndIf
    EndIf
    local0 = alphagethandle("tracklightsimage")
    If (tracklighttype = $FFFFFFFF) Then
        EntityBlend(local0\e[$00], $00)
    Else
        If (editortracklighttexture <> $00) Then
            FreeTexture(editortracklighttexture)
            editortracklighttexture = $00
        EndIf
        editortracklighttexture = LoadTexture((("Gfx\light" + (Str tracklighttype)) + ".png"), $01)
        If (editortracklighttexture <> $00) Then
            EntityTexture(local0\e[$00], editortracklighttexture, $00, $00)
            EntityBlend(local0\e[$00], $01)
        EndIf
    EndIf
    Return $00
End Function