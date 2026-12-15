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
	If (KeyDown($D0)) cam_move_y = -1
	If (KeyDown($C8)) cam_move_y =  1
	
	If (MouseX() < mouse_border) cam_move_x = cam_move_x - (1 - (MouseX() / mouse_border))
	If (MouseY() < mouse_border) cam_move_y = cam_move_y - (1 - (MouseY() / mouse_border))
	If (MouseX() > GraphicsWidth () - mouse_border - 1) cam_move_x = cam_move_x + ((MouseX() - GraphicsWidth () + mouse_border + 1) / mouse_border)
	If (MouseY() > GraphicsHeight() - mouse_border - 1) cam_move_y = cam_move_y + ((MouseY() - GraphicsHeight() + mouse_border + 1) / mouse_border)
	
	TFormVector(cam_speed*cam_move_x, 0.0, -cam_speed*cam_move_y, editorcamerapivot, $00)
	xpos = (xpos + TFormedX())
	zpos = (zpos + TFormedZ())

    If ((0.0 > xpos) And (Not ((510 > zpos) And (-514 < zpos)))) Then
        xpos = 0.0
    EndIf
    If (-512.0 > xpos) Then
        xpos = -512.0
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