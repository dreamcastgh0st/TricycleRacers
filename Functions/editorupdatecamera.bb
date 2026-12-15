Function editorupdatecamera%()
    Local local0#
    Local local1#
    Local local2#

	Local cam_speed#
	cam_speed = 10.0 * (zoom / 1220.0)
	DebugLog cam_speed

    If ((keydown($CB) Or (mousex() < $01)) <> 0) Then
        TFormVector(-cam_speed, 0.0, 0.0, editorcamerapivot, $00)
        xpos = (xpos + tformedx())
        zpos = (zpos + TFormedZ())
    EndIf
    If ((keydown($CD) Or (mousex() > (graphicswidth() - $02))) <> 0) Then
        TFormVector(cam_speed, 0.0, 0.0, editorcamerapivot, $00)
        xpos = (xpos + tformedx())
        zpos = (zpos + TFormedZ())
    EndIf
    If ((keydown($D0) Or (mousey() > (graphicsheight() - $02))) <> 0) Then
        TFormVector(0.0, 0.0, -cam_speed, editorcamerapivot, $00)
        xpos = (xpos + tformedx())
        zpos = (zpos + TFormedZ())
    EndIf
    If ((keydown($C8) Or (mousey() < $01)) <> 0) Then
        TFormVector(0.0, 0.0, cam_speed, editorcamerapivot, $00)
        xpos = (xpos + tformedx())
        zpos = (zpos + TFormedZ())
    EndIf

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