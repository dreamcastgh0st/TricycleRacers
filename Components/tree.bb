Dialect "secure"

Type tree
    Field Field0%
    Field Field1#
    Field Field2#
    Field Field3#
    Field Field4%
    Field Field5#
    Field Field6#
    Field Field7#
    Field Field8%
    Field Field9%
    Field Field10#
    Field Field11%
    Field Field12%
    Field Field13%
End Type

Type treecluster
    Field Field0%
    Field Field1#
    Field Field2#
    Field Field3#
    Field Field4%
    Field Field5%
    Field Field6%
    Field Field7%
End Type

Type treeleaf
    Field Field0#
    Field Field1#
    Field Field2#
End Type

Global treeaddvertvcoord%

Dim treetexture%($0A)
Dim treeleaftexture%($0A)

Function treeaddbranch%(arg0%, arg1%, arg2%, arg3%, arg4%, arg5#, arg6#, arg7#, arg8%, arg9#, arg10#)
    Local local0%
    Local local1%
    Local local2#
    Local local3#
    Local local4#
    Local local5.treeleaf
    Local local6%
    local0 = createpivot($00)
    positionentity(local0, entityx(arg2, $01), entityy(arg2, $01), entityz(arg2, $01), $00)
    rotateentity(local0, entitypitch(arg2, $01), entityyaw(arg2, $01), entityroll(arg2, $01), $00)
    local1 = $01
    local2 = ((arg6 - arg5) / (Float arg8))
    local3 = (arg7 / (Float arg8))
    If (arg3 = $FFFFFFFF) Then
        scaleentity(local0, arg5, arg5, arg5, $00)
        arg3 = treeaddverts(arg0, arg1, local0, $FFFFFFFF)
    EndIf
    While (local1 <= arg8)
        local4 = ((local2 * (Float local1)) + arg5)
        turnentity(local0, arg9, 0.0, arg10, $00)
        scaleentity(local0, local4, local4, local4, $00)
        moveentity(local0, 0.0, local3, 0.0)
        arg3 = treeaddverts(arg0, arg1, local0, arg3)
        local1 = (local1 + $01)
        local5 = (New treeleaf)
        local5\Field0 = entityx(local0, $01)
        local5\Field1 = entityy(local0, $01)
        local5\Field2 = entityz(local0, $01)
    Wend
    If (arg4 > $00) Then
        For local6 = $01 To arg4 Step $01
            turnentity(local0, 0.0, ((360.0 / (Float arg4)) * (Float local6)), 0.0, $00)
            If (local6 = $01) Then
                treeaddbranch(arg0, arg1, local0, arg3, $00, local4, (local4 * 0.5), (arg7 * 0.5), $02, rnd(-34.0, -34.0), rnd(0.0, 0.0))
            Else
                arg3 = treeaddbranch(arg0, arg1, local0, $FFFFFFFF, $00, local4, (local4 * 0.5), (arg7 * 0.5), $02, rnd(-34.0, -34.0), rnd(0.0, 0.0))
            EndIf
        Next
    EndIf
    local5 = (New treeleaf)
    local5\Field0 = entityx(local0, $01)
    local5\Field1 = entityy(local0, $01)
    local5\Field2 = entityz(local0, $01)
    freeentity(local0)
    Return arg3
    Return $00
End Function

Function treeaddverts%(arg0%, arg1%, arg2%, arg3%)
    Local local0#
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    Local local9#
    Local local10#
    Local local11%
    Local local12%
    treeaddvertvcoord = ($02 - treeaddvertvcoord)
    local0 = (Float treeaddvertvcoord)
    local1 = 1.0
    tformpoint(-0.5, 0.0, -0.5, arg2, arg0)
    local2 = tformedx()
    local3 = tformedy()
    local4 = tformedz()
    tformpoint(0.0, 0.0, 0.5, arg2, arg0)
    local5 = tformedx()
    local6 = tformedy()
    local7 = tformedz()
    tformpoint(0.5, 0.0, -0.5, arg2, arg0)
    local8 = tformedx()
    local9 = tformedy()
    local10 = tformedz()
    local11 = addvertex(arg1, local2, local3, local4, 0.0, local0, 1.0)
    addvertex(arg1, local5, local6, local7, local1, local0, 1.0)
    addvertex(arg1, local5, local6, local7, 0.0, local0, 1.0)
    addvertex(arg1, local8, local9, local10, local1, local0, 1.0)
    addvertex(arg1, local8, local9, local10, 0.0, local0, 1.0)
    addvertex(arg1, local2, local3, local4, local1, local0, 1.0)
    If (arg3 <> $FFFFFFFF) Then
        local12 = (local11 - $06)
        addtriangle(arg1, (local12 + $00), (local12 + $06), (local12 + $07))
        addtriangle(arg1, (local12 + $00), (local12 + $07), (local12 + $01))
        addtriangle(arg1, (local12 + $02), (local12 + $08), (local12 + $09))
        addtriangle(arg1, (local12 + $02), (local12 + $09), (local12 + $03))
        addtriangle(arg1, (local12 + $04), (local12 + $0A), (local12 + $0B))
        addtriangle(arg1, (local12 + $04), (local12 + $0B), (local12 + $05))
        addtriangle(arg1, (local12 + $07), (local12 + $06), (local12 + $00))
        addtriangle(arg1, (local12 + $01), (local12 + $07), (local12 + $00))
        addtriangle(arg1, (local12 + $09), (local12 + $08), (local12 + $02))
        addtriangle(arg1, (local12 + $03), (local12 + $09), (local12 + $02))
        addtriangle(arg1, (local12 + $0B), (local12 + $0A), (local12 + $04))
        addtriangle(arg1, (local12 + $05), (local12 + $0B), (local12 + $04))
    EndIf
    Return local11
    Return $00
End Function

Function treeclear%()
    Local local0.treecluster
    Local local1%
    For local0 = Each treecluster
        treeclusterdelete(local0, $00)
    Next
    For local1 = $00 To $0A Step $01
        If (treetexture(local1) <> $00) Then
            freetexture(treetexture(local1))
            treetexture(local1) = $00
        EndIf
        If (treeleaftexture(local1) <> $00) Then
            freetexture(treeleaftexture(local1))
            treeleaftexture(local1) = $00
        EndIf
    Next
    Delete Each tree
    Return $00
End Function

Function treecluster.treecluster(arg0%, arg1#, arg2#, arg3#)
    Local local0.treecluster
    Local local1%
    local0 = (New treecluster)
    local0\Field0 = arg0
    local0\Field1 = arg1
    local0\Field2 = arg2
    local0\Field3 = arg3
    local0\Field4 = createmesh($00)
    local0\Field5 = createsurface(local0\Field4, $00)
    If (treetexture(local0\Field0) <> $00) Then
        entitytexture(local0\Field4, treetexture(local0\Field0), $00, $00)
    EndIf
    local0\Field6 = createmesh($00)
    local0\Field7 = createsurface(local0\Field6, $00)
    entityfx(local0\Field6, $01)
    entitycolor(local0\Field6, 0.0, 150.0, 0.0)
    local1 = local0\Field0
    If (local1 = $03) Then
        entitycolor(local0\Field6, 180.0, 0.0, 0.0)
    EndIf
    positionentity(local0\Field4, local0\Field1, local0\Field2, local0\Field3, $00)
    positionentity(local0\Field6, local0\Field1, local0\Field2, local0\Field3, $00)
    If (treeleaftexture(local0\Field0) <> $00) Then
        entitytexture(local0\Field6, treeleaftexture(local0\Field0), $00, $00)
    EndIf
    treeupdate()
    Return local0
    Return Null
End Function

Function treeclusterclear%()
    Local local0.treecluster
    For local0 = Each treecluster
        clearsurface(local0\Field5, $01, $01)
        clearsurface(local0\Field7, $01, $01)
    Next
    Return $00
End Function

Function treeclusterdelete%(arg0.treecluster, arg1%)
    freeentity(arg0\Field4)
    freeentity(arg0\Field6)
    Delete arg0
    If (arg1 = $01) Then
        treeupdate()
    EndIf
    Return $00
End Function

Function treeclusterfind.treecluster(arg0%, arg1#, arg2#, arg3#)
    Local local0#
    Local local1.treecluster
    Local local2.treecluster
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    local0 = 1000000.0
    local1 = (First treecluster)
    For local2 = Each treecluster
        If (local2\Field0 = arg0) Then
            local3 = (arg1 - local2\Field1)
            local4 = (arg2 - local2\Field2)
            local5 = (arg3 - local2\Field3)
            local6 = (((local3 * local3) + (local4 * local4)) + (local5 * local5))
            If (local0 > local6) Then
                local1 = local2
                local0 = local6
            EndIf
        EndIf
    Next
    Return local1
    Return Null
End Function

Function treeclustersettype%(arg0%)
    Local local0.treecluster
    For local0 = Each treecluster
        entitytype(local0\Field4, arg0, $00)
    Next
    Return $00
End Function

Function treeclusterupdate%()
    Local local0.treecluster
    For local0 = Each treecluster
        updatenormals(local0\Field4)
        updatenormals(local0\Field6)
    Next
    Return $00
End Function

Function treedelete%(arg0.tree, arg1%)
    Delete arg0
    If (arg1 = $01) Then
        treeupdate()
    EndIf
    Return $00
End Function

Function treegenerate%(arg0#, arg1#, arg2#, arg3.treecluster, arg4#, arg5#, arg6#, arg7%, arg8%, arg9#, arg10%, arg11%, arg12%)
    Local local0%
    Local local1%
    Local local2%
    Local local3.treeleaf
    arg4 = (arg4 * 1.5)
    arg5 = (arg5 * 1.5)
    arg6 = (arg6 * 1.5)
    local0 = createpivot($00)
    positionentity(local0, arg0, arg1, arg2, $00)
    scaleentity(local0, arg5, arg5, arg5, $00)
    local1 = treeaddverts(arg3\Field4, arg3\Field5, local0, $FFFFFFFF)
    moveentity(local0, 0.0, arg4, 0.0)
    scaleentity(local0, (arg5 * 0.9), (arg5 * 0.9), (arg5 * 0.9), $00)
    local1 = treeaddverts(arg3\Field4, arg3\Field5, local0, local1)
    For local2 = $01 To arg7 Step $01
        rotateentity(local0, 0.0, ((360.0 / (Float arg7)) * (Float local2)), 0.0, $00)
        If (local2 = $01) Then
            treeaddbranch(arg3\Field4, arg3\Field5, local0, local1, (Int rnd(2.0, 5.0)), (arg5 * 0.9), 0.1, arg6, $02, rnd(-40.0, -20.0), rnd(-10.0, 10.0))
        Else
            local1 = treeaddbranch(arg3\Field4, arg3\Field5, local0, $FFFFFFFF, (Int rnd(2.0, 5.0)), (arg5 * 0.7), 0.1, arg6, $02, rnd(-40.0, -20.0), rnd(-10.0, 10.0))
        EndIf
    Next
    If (0.001 < arg9) Then
        For local3 = Each treeleaf
            scaleentity(local0, (3.0 * arg9), (3.0 * arg9), (3.0 * arg9), $00)
            positionentity(local0, local3\Field0, local3\Field1, local3\Field2, $01)
            rotateentity(local0, rnd(-60.0, 60.0), rnd(360.0, 0.0), rnd(360.0, 0.0), $00)
            tformpoint(-1.0, -1.0, 0.0, local0, arg3\Field6)
            local1 = addvertex(arg3\Field7, tformedx(), tformedy(), tformedz(), 0.0, 1.0, 1.0)
            tformpoint(-1.0, 1.0, 0.0, local0, arg3\Field6)
            addvertex(arg3\Field7, tformedx(), tformedy(), tformedz(), 0.0, 0.0, 1.0)
            tformpoint(1.0, 1.0, 0.0, local0, arg3\Field6)
            addvertex(arg3\Field7, tformedx(), tformedy(), tformedz(), 1.0, 0.0, 1.0)
            tformpoint(1.0, -1.0, 0.0, local0, arg3\Field6)
            addvertex(arg3\Field7, tformedx(), tformedy(), tformedz(), 1.0, 1.0, 1.0)
            addtriangle(arg3\Field7, (local1 + $00), (local1 + $01), (local1 + $02))
            addtriangle(arg3\Field7, (local1 + $00), (local1 + $02), (local1 + $03))
            addtriangle(arg3\Field7, (local1 + $02), (local1 + $01), (local1 + $00))
            addtriangle(arg3\Field7, (local1 + $03), (local1 + $02), (local1 + $00))
        Next
    EndIf
    Delete Each treeleaf
    freeentity(local0)
    Return $00
End Function

Function treeinit%()
    Local local0%
    For local0 = $00 To $0A Step $01
        treetexture(local0) = loadtexture((("Gfx\Bark" + (Str local0)) + ".png"), $39)
        treeleaftexture(local0) = loadtexture((("Gfx\Leaf" + (Str local0)) + ".png"), $3D)
    Next
    Return $00
End Function

Function treemove%(arg0.tree, arg1#, arg2#, arg3#, arg4%)
    arg0\Field1 = arg1
    arg0\Field2 = arg2
    arg0\Field3 = arg3
    If (arg4 = $00) Then
        treeupdate()
    EndIf
    Return $00
End Function

Function treenew.tree(arg0%, arg1#, arg2#, arg3#, arg4%)
    Local local0.tree
    local0 = (New tree)
    local0\Field0 = arg0
    local0\Field1 = arg1
    local0\Field2 = arg2
    local0\Field3 = arg3
    local0\Field4 = rand($00, $F4240)
    Select local0\Field0
        Case $00
            local0\Field5 = rnd(1.8, 4.0)
            local0\Field6 = rnd(0.5, 2.0)
            local0\Field7 = rnd(2.0, 6.0)
            local0\Field8 = rand($02, $03)
            local0\Field9 = rand($01, $03)
            local0\Field10 = 1.0
            local0\Field11 = $00
            local0\Field12 = $96
            local0\Field13 = $00
        Case $01
            local0\Field5 = rnd(4.0, 6.0)
            local0\Field6 = rnd(0.8, 1.0)
            local0\Field7 = rnd(2.5, 4.0)
            local0\Field8 = rand($02, $03)
            local0\Field9 = rand($01, $01)
            local0\Field10 = 0.65
            local0\Field11 = $00
            local0\Field12 = $BE
            local0\Field13 = $00
        Case $02
            local0\Field5 = rnd(0.65, 0.8)
            local0\Field6 = rnd(0.25, 0.6)
            local0\Field7 = rnd(1.0, 1.0)
            local0\Field8 = rand($01, $03)
            local0\Field9 = rand($01, $02)
            local0\Field10 = 0.45
            local0\Field11 = $00
            local0\Field12 = $96
            local0\Field13 = $00
        Case $03
            local0\Field5 = rnd(0.4, 0.8)
            local0\Field6 = rnd(0.25, 0.6)
            local0\Field7 = rnd(1.0, 1.0)
            local0\Field8 = rand($01, $03)
            local0\Field9 = rand($01, $02)
            local0\Field10 = 0.35
            local0\Field11 = $B4
            local0\Field12 = $00
            local0\Field13 = $00
        Case $04
            local0\Field5 = rnd(1.8, 4.0)
            local0\Field6 = rnd(0.5, 2.0)
            local0\Field7 = rnd(2.0, 6.0)
            local0\Field8 = rand($02, $03)
            local0\Field9 = rand($01, $03)
            local0\Field10 = 0.0
            local0\Field11 = $00
            local0\Field12 = $96
            local0\Field13 = $00
    End Select
    If (arg4 = $00) Then
        treeupdate()
    EndIf
    Return local0
    Return Null
End Function

Function treeupdate%()
    Local local0.tree
    Local local1.treecluster
    treeclusterclear()
    For local0 = Each tree
        local1 = treeclusterfind(local0\Field0, local0\Field1, local0\Field2, local0\Field3)
        If (local1 <> Null) Then
            seedrnd(local0\Field4)
            treegenerate(local0\Field1, local0\Field2, local0\Field3, local1, local0\Field5, local0\Field6, local0\Field7, local0\Field8, local0\Field9, local0\Field10, local0\Field11, local0\Field12, local0\Field13)
        EndIf
    Next
    treeclusterupdate()
    Return $00
End Function
