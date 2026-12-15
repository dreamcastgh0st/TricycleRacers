Function playertrackposition%()
    Local local0%
    Local local1.bezier
    Local local2%
    Local local3#
    Local local4.player
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    Local local9#
    Local local10#
    Local local11#
    Local local12#
    Local local13%
    local0 = createpivot($00)
    local1 = (First bezier)
    local2 = $00
    local3 = 0.15
    For local4 = Each player
        local5 = local3
        local6 = ((((((3.0 * local1\px[$02]) * ((1.0 - local5) ^ 2.0)) * local5) + (((1.0 - local5) ^ 3.0) * local1\px[$00])) + (((3.0 * local1\px[$03]) * (1.0 - local5)) * (local5 ^ 2.0))) + ((local5 ^ 3.0) * local1\px[$01]))
        local7 = ((((((3.0 * local1\pz[$02]) * ((1.0 - local5) ^ 2.0)) * local5) + (((1.0 - local5) ^ 3.0) * local1\pz[$00])) + (((3.0 * local1\pz[$03]) * (1.0 - local5)) * (local5 ^ 2.0))) + ((local5 ^ 3.0) * local1\pz[$01]))
        local5 = (local3 + 0.005)
        local8 = ((((((3.0 * local1\px[$02]) * ((1.0 - local5) ^ 2.0)) * local5) + (((1.0 - local5) ^ 3.0) * local1\px[$00])) + (((3.0 * local1\px[$03]) * (1.0 - local5)) * (local5 ^ 2.0))) + ((local5 ^ 3.0) * local1\px[$01]))
        local9 = ((((((3.0 * local1\pz[$02]) * ((1.0 - local5) ^ 2.0)) * local5) + (((1.0 - local5) ^ 3.0) * local1\pz[$00])) + (((3.0 * local1\pz[$03]) * (1.0 - local5)) * (local5 ^ 2.0))) + ((local5 ^ 3.0) * local1\pz[$01]))
        local10 = (local6 - local8)
        local11 = (local7 - local9)
        local12 = atan2(local10, (- local11))
        local13 = linepick(local6, 500.0, local7, 0.0, -600.0, 0.0, 0.0)
        positionentity(local0, pickedx(), (pickedy() + 8.0), pickedz(), $00)
        rotateentity(local0, 0.0, local12, 0.0, $00)
        Select local2
            Case $00
                tformpoint(((- trackwidth) / 4.0), 0.0, 0.0, local0, $00)
            Case $01
                tformpoint(0.0, 0.0, 0.0, local0, $00)
            Case $02
                tformpoint((trackwidth / 4.0), 0.0, 0.0, local0, $00)
        End Select
        rotateentity(local4\Field4, 0.0, local12, 0.0, $00)
        local4\Field14 = tformedx()
        local4\Field15 = tformedy()
        local4\Field16 = tformedz()
        entitytype(local4\Field4, $00, $00)
        positionentity(local4\Field4, local4\Field14, local4\Field15, local4\Field16, $01)
        entitytype(local4\Field4, $02, $00)
        local2 = (local2 + $01)
        If (local2 > $02) Then
            local2 = $00
            local3 = (local3 + 0.04)
        EndIf
        local4\Field35 = $01
    Next
    freeentity(local0)
    updateworld(1.0)
    Return $00
End Function
