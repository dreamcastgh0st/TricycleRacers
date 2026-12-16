Dialect "secure"

Type bullet
    Field Field0.player
    Field Field1%
    Field Field2.emitter
    Field Field3#
    Field Field4%
End Type

Function bulletdelete%(arg0.bullet)
    If (arg0\Field2 <> Null) Then
        emitterdelete(arg0\Field2)
    EndIf
    freeentity(arg0\Field1)
    Delete arg0
    Return $00
End Function

Function bulletdeleteall%()
    Local local0.bullet
    For local0 = Each bullet
        bulletdelete(local0)
    Next
    Return $00
End Function

Function bulletnew.bullet(arg0.player, arg1#, arg2#, arg3#, arg4#, arg5#, arg6#, arg7.emittertype, arg8#, arg9%)
    Local local0.bullet
    local0 = (New bullet)
    local0\Field0 = arg0
    local0\Field1 = createpivot($00)
    local0\Field2 = emitternew(arg7, arg1, arg2, arg3, $00, local0\Field1, 0.0, 0.0, 0.0)
    positionentity(local0\Field1, arg1, arg2, arg3, $00)
    rotateentity(local0\Field1, arg4, arg5, arg6, $00)
    local0\Field3 = arg8
    local0\Field4 = (millisecs() + arg9)
    entityradius(local0\Field1, 0.05, 0.0)
    entitytype(local0\Field1, $02, $00)
    Return local0
    Return Null
End Function

Function bulletupdate%()
    Local local0.bullet
    Local local1#
    Local local2#
    Local local3#
    Local local4.player
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    For local0 = Each bullet
        moveentity(local0\Field1, 0.0, 0.0, local0\Field3)
        If ((((entitycollided(local0\Field1, $01) Or entitycollided(local0\Field1, $03)) Or entitycollided(local0\Field1, $04)) Or (millisecs() > local0\Field4)) <> 0) Then
            bulletdelete(local0)
        Else
            local1 = entityx(local0\Field1, $00)
            local2 = entityy(local0\Field1, $00)
            local3 = entityz(local0\Field1, $00)
            For local4 = Each player
                If (local4\Field39 = $00) Then
                    If (local4 <> local0\Field0) Then
                        local5 = (local4\Field14 - local1)
                        local6 = (local4\Field15 - local2)
                        local7 = (local4\Field16 - local3)
                        local8 = (((local5 * local5) + (local6 * local6)) + (local7 * local7))
                        If (4.0 > local8) Then
                            If (rand($63, $01) < $32) Then
                                tformvector(rnd(0.25, 0.35), rnd(0.6, 0.8), 0.0, local4\Field4, $00)
                            Else
                                tformvector((- rnd(0.25, 0.35)), rnd(0.6, 0.8), 0.0, local4\Field4, $00)
                            EndIf
                            local4\Field23 = (local4\Field23 + tformedx())
                            local4\Field24 = (local4\Field24 + tformedy())
                            local4\Field25 = (local4\Field25 + tformedz())
                            bulletdelete(local0)
                            Exit
                        EndIf
                    EndIf
                EndIf
            Next
        EndIf
    Next
    Return $00
End Function
