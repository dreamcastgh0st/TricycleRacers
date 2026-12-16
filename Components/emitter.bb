Dialect "secure"

Type emitter
    Field Field0.emittertype
    Field Field1%
    Field Field2#
    Field Field3#
    Field Field4#
    Field Field5%
    Field Field6%
    Field Field7%
    Field Field8%
    Field Field9#
    Field Field10#
    Field Field11#
End Type

Type emittertype
    Field Field0%
    Field Field1%
    Field Field2%
    Field Field3%
    Field Field4%
    Field Field5%
    Field Field6%
    Field Field7%
    Field Field8%
    Field Field9%
    Field Field10#
    Field Field11#
    Field Field12#
    Field Field13#
    Field Field14#
    Field Field15#
    Field Field16#
    Field Field17#
    Field Field18#
    Field Field19#
    Field Field20#
    Field Field21#
    Field Field22#
    Field Field23$
End Type

Global emittermesh%
Global emittersurface%

Function emitterdelete%(arg0.emitter)
    Local local0.particle
    For local0 = Each particle
        If (local0\Field0 = arg0) Then
            local0\Field0\Field1 = $00
        EndIf
    Next
    Delete arg0
    Return $00
End Function

Function emitterdeleteall%()
    Local local0.emitter
    For local0 = Each emitter
        emitterdelete(local0)
    Next
    Return $00
End Function

Function emitternew.emitter(arg0.emittertype, arg1#, arg2#, arg3#, arg4%, arg5%, arg6#, arg7#, arg8#)
    Local local0.emitter
    local0 = (New emitter)
    local0\Field0 = arg0
    local0\Field2 = arg1
    local0\Field3 = arg2
    local0\Field4 = arg3
    local0\Field5 = arg4
    local0\Field6 = (millisecs() + arg4)
    local0\Field1 = arg5
    If (local0\Field1 <> $00) Then
        local0\Field9 = arg6
        local0\Field10 = arg7
        local0\Field11 = arg8
        tformpoint(arg6, arg7, arg8, local0\Field1, $00)
        local0\Field2 = tformedx()
        local0\Field3 = tformedy()
        local0\Field4 = tformedz()
    EndIf
    Return local0
    Return Null
End Function

Function emitterrender%(arg0%)
    Local local0#
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    Local local9.particle
    Local local10#
    Local local11#
    Local local12#
    Local local13#
    Local local14#
    Local local15#
    Local local16#
    Local local17#
    Local local18#
    Local local19#
    local0 = entityx(arg0, $01)
    local1 = entityy(arg0, $01)
    local2 = entityz(arg0, $01)
    tformvector(-1.0, 0.0, 0.0, arg0, $00)
    local3 = tformedx()
    local4 = tformedy()
    local5 = tformedz()
    tformvector(0.0, -1.0, 0.0, arg0, $00)
    local6 = tformedx()
    local7 = tformedy()
    local8 = tformedz()
    For local9 = Each particle
        local10 = (local3 * local9\Field20)
        local11 = ((local4 * local9\Field20) * 1.5)
        local12 = (local5 * local9\Field20)
        local13 = (local6 * local9\Field20)
        local14 = ((local7 * local9\Field20) * 1.5)
        local15 = (local8 * local9\Field20)
        local16 = (local9\Field20 / 2.0)
        local17 = (local9\Field3 - local13)
        local18 = (local9\Field4 - local14)
        local19 = (local9\Field5 - local15)
        vertexcoords(emittersurface, local9\Field2, local17, (local18 - local16), local19)
        local17 = ((local17 + local13) - local10)
        local18 = ((local18 + local14) - local11)
        local19 = ((local19 + local15) - local12)
        vertexcoords(emittersurface, (local9\Field2 + $01), local17, (local18 - local16), local19)
        local17 = ((local17 + local10) + local10)
        local18 = ((local18 + local11) + local11)
        local19 = ((local19 + local12) + local12)
        vertexcoords(emittersurface, (local9\Field2 + $02), local17, (local18 - local16), local19)
    Next
    Return $00
End Function

Function emittersystemclear%()
    If (emittermesh <> $00) Then
        freeentity(emittermesh)
        emittermesh = $00
    EndIf
    emittersurface = $00
    particlequadcurrent = $00
    emitterdeleteall()
    Delete Each particle
    Return $00
End Function

Function emittersysteminit%()
    Local local0%
    Local local1%
    emittersystemclear()
    local0 = loadbrush("Gfx\Light1.png", $3B, 1.0, 1.0)
    emittermesh = createmesh($00)
    emittersurface = createsurface(emittermesh, local0)
    entityfx(emittermesh, $03)
    entityblend(emittermesh, $03)
    freebrush(local0)
    Dim particlequad%($180)
    Dim particlequadassigned%($180)
    For local1 = $00 To $180 Step $01
        particlequad(local1) = addvertex(emittersurface, 0.0, 0.0, 0.0, 0.5, -0.4, 1.0)
        addvertex(emittersurface, 0.0, 0.0, 0.0, 1.4, 1.0, 1.0)
        addvertex(emittersurface, 0.0, 0.0, 0.0, -0.4, 1.0, 1.0)
        addtriangle(emittersurface, particlequad(local1), (particlequad(local1) + $01), (particlequad(local1) + $02))
        vertexcolor(emittersurface, particlequad(local1), 0.0, 0.0, 0.0, 0.0)
        vertexcolor(emittersurface, (particlequad(local1) + $01), 0.0, 0.0, 0.0, 0.0)
        vertexcolor(emittersurface, (particlequad(local1) + $02), 0.0, 0.0, 0.0, 0.0)
        vertexcoords(emittersurface, particlequad(local1), 0.0, -500000.0, 0.0)
        vertexcoords(emittersurface, (particlequad(local1) + $01), 0.0, -500000.0, 0.0)
        vertexcoords(emittersurface, (particlequad(local1) + $02), 0.0, -500000.0, 0.0)
    Next
    Return $00
End Function

Function emittertypedelete%(arg0.emittertype)
    Delete arg0
    Return $00
End Function

Function emittertypenew.emittertype(arg0%, arg1%, arg2#, arg3#, arg4%, arg5%, arg6%, arg7%, arg8%, arg9%, arg10#, arg11#, arg12#, arg13#, arg14#, arg15#, arg16#, arg17#, arg18#, arg19#, arg20#, arg21#, arg22#)
    Local local0.emittertype
    local0 = (New emittertype)
    local0\Field0 = arg0
    local0\Field1 = arg1
    local0\Field2 = (Int arg2)
    local0\Field3 = (Int arg3)
    local0\Field4 = arg4
    local0\Field5 = arg5
    local0\Field6 = arg6
    local0\Field7 = arg7
    local0\Field8 = arg8
    local0\Field9 = arg9
    local0\Field10 = arg10
    local0\Field11 = arg11
    local0\Field12 = (arg12 / 2.0)
    local0\Field13 = (arg13 / 2.0)
    local0\Field14 = arg14
    local0\Field15 = arg15
    local0\Field16 = arg16
    local0\Field17 = arg17
    local0\Field18 = arg18
    local0\Field19 = arg19
    local0\Field20 = arg20
    local0\Field21 = arg21
    local0\Field22 = arg22
    Return local0
    Return Null
End Function

Function emitterupdate%()
    Local local0.emitter
    Local local1%
    Local local2.particle
    For local0 = Each emitter
        If (local0\Field8 = $00) Then
            If (millisecs() > local0\Field7) Then
                local0\Field7 = (millisecs() + local0\Field0\Field0)
                For local1 = $01 To local0\Field0\Field1 Step $01
                    particlenew(local0)
                Next
            EndIf
            If (local0\Field5 > $00) Then
                If (millisecs() > local0\Field6) Then
                    emitterdelete(local0)
                EndIf
            EndIf
        EndIf
    Next
    For local2 = Each particle
        If (local2\Field13 > $00) Then
            If (millisecs() < (local2\Field13 + (Int rnd((Float local2\Field14), (Float local2\Field15))))) Then
                local2\Field3 = (local2\Field3 + local2\Field6)
                local2\Field4 = (local2\Field4 + local2\Field7)
                local2\Field5 = (local2\Field5 + local2\Field8)
                local2\Field9 = (local2\Field9 + local2\Field16)
                local2\Field10 = (local2\Field10 + local2\Field17)
                local2\Field11 = (local2\Field11 + local2\Field18)
                local2\Field12 = (local2\Field12 + local2\Field19)
                vertexcolor(emittersurface, local2\Field2, (Float local2\Field9), (Float local2\Field10), (Float local2\Field11), local2\Field12)
                vertexcolor(emittersurface, (local2\Field2 + $01), (Float local2\Field9), (Float local2\Field10), (Float local2\Field11), local2\Field12)
                vertexcolor(emittersurface, (local2\Field2 + $02), (Float local2\Field9), (Float local2\Field10), (Float local2\Field11), local2\Field12)
                If (0.0 >= local2\Field12) Then
                    vertexcoords(emittersurface, local2\Field2, 0.0, -50000.0, 0.0)
                    vertexcoords(emittersurface, (local2\Field2 + $01), 0.0, -50000.0, 0.0)
                    vertexcoords(emittersurface, (local2\Field2 + $02), 0.0, -50000.0, 0.0)
                    vertexcolor(emittersurface, local2\Field2, 0.0, 0.0, 0.0, 0.0)
                    vertexcolor(emittersurface, (local2\Field2 + $01), 0.0, 0.0, 0.0, 0.0)
                    vertexcolor(emittersurface, (local2\Field2 + $02), 0.0, 0.0, 0.0, 0.0)
                    particlequadassigned(local2\Field1) = $00
                    Delete local2
                EndIf
            Else
                vertexcoords(emittersurface, local2\Field2, 0.0, -50000.0, 0.0)
                vertexcoords(emittersurface, (local2\Field2 + $01), 0.0, -50000.0, 0.0)
                vertexcoords(emittersurface, (local2\Field2 + $02), 0.0, -50000.0, 0.0)
                vertexcolor(emittersurface, local2\Field2, 0.0, 0.0, 0.0, 0.0)
                vertexcolor(emittersurface, (local2\Field2 + $01), 0.0, 0.0, 0.0, 0.0)
                vertexcolor(emittersurface, (local2\Field2 + $02), 0.0, 0.0, 0.0, 0.0)
                particlequadassigned(local2\Field1) = $00
                Delete local2
            EndIf
        EndIf
    Next
    Return $00
End Function
