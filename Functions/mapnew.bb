Function mapnew%(arg0%, arg1#)
    Local local0#
    Local local1%
    Local local2%
    Local local3#
    Local local4#
    Local local5#
    Local local6%
    Local local7%
    Local local8.bezier
    Local local9#
    Local local10#
    Local local11#
    Local local12#
    Local local13#
    Local local14#
    Local local15#
    Local local16#
    Local local17%
    Local local18#
    mapdelete()
    cleartexturefilters()
    local0 = 0.001
    local1 = loadbrush("Gfx\maproad.png", $03, 1.0, 1.0)
    mapentity = createmesh($00)
    local2 = createsurface(mapentity, local1)
    local3 = 8.0
    local4 = trackwidth
    local5 = (local4 / 2.0)
    local6 = createpivot($00)
    local7 = $FFFFFFFE
    local8 = (First bezier)
    local9 = (- arg1)
    local10 = ((((((3.0 * local8\px[$02]) * ((1.0 - local9) ^ 2.0)) * local9) + (((1.0 - local9) ^ 3.0) * local8\px[$00])) + (((3.0 * local8\px[$03]) * (1.0 - local9)) * (local9 ^ 2.0))) + ((local9 ^ 3.0) * local8\px[$01]))
    local11 = ((((((3.0 * local8\pz[$02]) * ((1.0 - local9) ^ 2.0)) * local9) + (((1.0 - local9) ^ 3.0) * local8\pz[$00])) + (((3.0 * local8\pz[$03]) * (1.0 - local9)) * (local9 ^ 2.0))) + ((local9 ^ 3.0) * local8\pz[$01]))
    For local8 = Each bezier
        local9 = 0.0
        While (1.0 > local9)
            local12 = ((((((3.0 * local8\px[$02]) * ((1.0 - local9) ^ 2.0)) * local9) + (((1.0 - local9) ^ 3.0) * local8\px[$00])) + (((3.0 * local8\px[$03]) * (1.0 - local9)) * (local9 ^ 2.0))) + ((local9 ^ 3.0) * local8\px[$01]))
            local13 = ((((((3.0 * local8\pz[$02]) * ((1.0 - local9) ^ 2.0)) * local9) + (((1.0 - local9) ^ 3.0) * local8\pz[$00])) + (((3.0 * local8\pz[$03]) * (1.0 - local9)) * (local9 ^ 2.0))) + ((local9 ^ 3.0) * local8\pz[$01]))
            local14 = (local10 - local12)
            local15 = (local11 - local13)
            local16 = sqr((((local14 * local14) + (Float (local17 * local17))) + (local15 * local15)))
            If (local3 < local16) Then
                positionentity(local6, local12, 0.0, local13, $00)
                rotateentity(local6, 0.0, atan2(local14, (- local15)), 0.0, $00)
                local18 = (1.0 - local18)
                tformpoint((- local5), 0.0, 0.0, local6, $00)
                addvertex(local2, tformedx(), tformedy(), tformedz(), 0.0, local18, 1.0)
                tformpoint(local5, 0.0, 0.0, local6, $00)
                addvertex(local2, tformedx(), tformedy(), tformedz(), 1.0, local18, 1.0)
                If (local7 > $FFFFFFFE) Then
                    addtriangle(local2, (local7 + $02), (local7 + $01), local7)
                    addtriangle(local2, (local7 + $02), (local7 + $03), (local7 + $01))
                EndIf
                local10 = local12
                local11 = local13
                local7 = (local7 + $02)
            EndIf
            local9 = (local9 + arg1)
        Wend
    Next
    local7 = (local7 - $02)
    addtriangle(local2, local7, $00, $01)
    addtriangle(local2, local7, $01, (local7 + $01))
    freeentity(local6)
    entityfx(mapentity, $09)
    scaleentity(mapentity, local0, local0, local0, $00)
    rotateentity(mapentity, -90.0, 0.0, 0.0, $00)
    entityparent(mapentity, arg0, $00)
    positionentity(mapentity, -2.0, 0.5, 2.0, $00)
    Return $00
End Function
