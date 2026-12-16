Dialect "secure"

; a bezier curve with 4 control points
Type bezier
    Field px#[3]
    Field py#[3]
    Field pz#[3]
    Field h%[3]
    Field hl%[1]
    Field Field4.bezier
    Field Field5.bezier
    Field len#
End Type

Global curbezier.bezier
Global curbezierpoint%

Function updateline%(line%, cone%, ax#, ay#, az#, bx#, by#, bz#)
    dx# = bx - ax
    dy# = by - ay
    dz# = bz - az
    d# = Sqr(dx*dx + dy*dy + dz*dz)
    d_flat# = Sqr(dx*dx + dz*dz)

    phi# = ATan2(-dy, d_flat)
    theta# = ATan2(-dx, dz)

    positionentity(line, (ax + bx) / 2, (ay + by) / 2, (az + bz) / 2)
    scaleentity(line, 2.0, d / 2, 2.0)
    rotateentity(line, phi + 90, theta, 0)
    rotateentity(cone, phi + 90, theta, 0)
End Function

Function bezieraddto%(arg0.bezier)
    For num = 0 To 3
        Select num
        Case 2,3 ; control handles
            arg0\h[num] = createcone()
            EntityColor arg0\h[num], 0, 0, 255
            scaleentity(arg0\h[num], 4.0, 4.0, 4.0)
        Default ; anchor points
            arg0\h[num] = createcube()
            EntityColor arg0\h[num], 255, 0, 0
            scaleentity(arg0\h[num], 4.0, 4.0, 4.0)
        End Select
        positionentity(arg0\h[num], arg0\px[num], arg0\py[num] + 2, arg0\pz[num])
        entitypickmode(arg0\h[num], 2)
    Next

    arg0\hl[0] = createcylinder()
    EntityColor(arg0\hl[0], 0, 0, 255)

    arg0\hl[1] = createcylinder()
    EntityColor(arg0\hl[1], 0, 0, 255)

    updateline(arg0\hl[0], arg0\h[2], arg0\px[0], arg0\py[0] + 2, arg0\pz[0], arg0\px[2], arg0\py[2] + 2, arg0\pz[2])
    updateline(arg0\hl[1], arg0\h[3], arg0\px[1], arg0\py[1] + 2, arg0\pz[1], arg0\px[3], arg0\py[3] + 2, arg0\pz[3])

    arg0\len = bezierlength(arg0)
    Return $00
End Function

Function bezierconnect%()
    For b1.bezier = Each bezier
        b1\Field5 = Null
        b1\Field4 = Null
        For b2.bezier = Each bezier
            If (b1 <> b2) Then
                xdist = (b2\px[$00] - b1\px[$01])
                zdist = (b2\pz[$00] - b1\pz[$01])
                mag = ((xdist * xdist) + (zdist * zdist))
                If (16.0 > mag) Then
                    b1\Field5 = b2
                EndIf
                xdist = (b2\px[$01] - b1\px[$00])
                zdist = (b2\pz[$01] - b1\pz[$00])
                mag = ((xdist * xdist) + (zdist * zdist))
                If (16.0 > mag) Then
                    b1\Field4 = b2
                EndIf
            EndIf
        Next
    Next
    Return $00
End Function

Function bezierdelete%(arg0.bezier)
    Local local0%
    For local0 = $00 To $03 Step $01
        If (arg0\h[local0] <> $00) Then
            freeentity(arg0\h[local0])
        EndIf
    Next
    For local0 = 0 To 1
        If arg0\hl[local0] <> 0 Then
            FreeEntity(arg0\hl[local0])
        EndIf
    Next
    Delete arg0
    Return $00
End Function

Function bezierdeleteall%()
    Local local0.bezier
    For local0 = Each bezier
        bezierdelete(local0)
    Next
    Return $00
End Function

Function bezierfindload.bezier(arg0%)
    Local local0%
    Local local1.bezier
    local0 = $01
    For local1 = Each bezier
        If (arg0 = local0) Then
            Return local1
        EndIf
        local0 = (local0 + $01)
    Next
    Return Null
    Return Null
End Function

Function bezierfindsave%(arg0.bezier)
    Local local0%
    Local local1.bezier
    local0 = $01
    For local1 = Each bezier
        If (local1 = arg0) Then
            Return local0
        EndIf
        local0 = (local0 + $01)
    Next
    Return $00
    Return $00
End Function

Function bezierlength#(arg0.bezier)
    Local local0#
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    local0 = 0.0
    local1 = ((((((3.0 * arg0\px[$02]) * ((1.0 - local0) ^ 2.0)) * local0) + (((1.0 - local0) ^ 3.0) * arg0\px[$00])) + (((3.0 * arg0\px[$03]) * (1.0 - local0)) * (local0 ^ 2.0))) + ((local0 ^ 3.0) * arg0\px[$01]))
    local2 = ((((((3.0 * arg0\pz[$02]) * ((1.0 - local0) ^ 2.0)) * local0) + (((1.0 - local0) ^ 3.0) * arg0\pz[$00])) + (((3.0 * arg0\pz[$03]) * (1.0 - local0)) * (local0 ^ 2.0))) + ((local0 ^ 3.0) * arg0\pz[$01]))
    local3 = local1
    local4 = local2
    For local0 = 0.0 To 1.0 Step 0.001
        local1 = ((((((3.0 * arg0\px[$02]) * ((1.0 - local0) ^ 2.0)) * local0) + (((1.0 - local0) ^ 3.0) * arg0\px[$00])) + (((3.0 * arg0\px[$03]) * (1.0 - local0)) * (local0 ^ 2.0))) + ((local0 ^ 3.0) * arg0\px[$01]))
        local2 = ((((((3.0 * arg0\pz[$02]) * ((1.0 - local0) ^ 2.0)) * local0) + (((1.0 - local0) ^ 3.0) * arg0\pz[$00])) + (((3.0 * arg0\pz[$03]) * (1.0 - local0)) * (local0 ^ 2.0))) + ((local0 ^ 3.0) * arg0\pz[$01]))
        local5 = (local3 - local1)
        local6 = (local4 - local2)
        local7 = sqr(((local5 * local5) + (local6 * local6)))
        local8 = (local8 + local7)
        local3 = local1
        local4 = local2
    Next
    Return local8
    Return 0.0
End Function

Function beziermovepoint%(arg0.bezier, arg1%, arg2#, arg3#, arg4#)
    Local local2#
    Local local3#
    arg0\px[arg1] = arg2
    arg0\py[arg1] = arg3
    arg0\pz[arg1] = arg4
    Select arg1
        Case $00
            If (arg0\Field4 <> Null) Then
                arg0\Field4\px[$01] = arg0\px[$00]
                arg0\Field4\pz[$01] = arg0\pz[$00]
            EndIf
        Case $01
            If (arg0\Field5 <> Null) Then
                arg0\Field5\px[$00] = arg0\px[$01]
                arg0\Field5\pz[$00] = arg0\pz[$01]
            EndIf
    End Select
    Return $00
    If (arg0\Field4 <> Null) Then
        Select arg1
            Case $00
                arg0\Field4\px[$01] = arg2
                arg0\Field4\pz[$01] = arg4
            Case $02
                local2 = (arg0\px[$00] - arg0\px[$02])
                local3 = (arg0\pz[$00] - arg0\pz[$02])
                arg0\Field4\px[$03] = (arg0\px[$00] + local2)
                arg0\Field4\pz[$03] = (arg0\pz[$00] + local3)
        End Select
        bezierupdate(arg0\Field4, curbezier)
    EndIf
    If (arg0\Field5 <> Null) Then
        Select arg1
            Case $01
                arg0\Field5\px[$00] = arg2
                arg0\Field5\pz[$00] = arg4
            Case $03
                local2 = (arg0\px[$01] - arg0\px[$03])
                local3 = (arg0\pz[$01] - arg0\pz[$03])
                arg0\Field5\px[$02] = (arg0\px[$01] + local2)
                arg0\Field5\pz[$02] = (arg0\pz[$01] + local3)
        End Select
        bezierupdate(arg0\Field5, curbezier)
    EndIf
    Return $00
End Function

Function beziernew.bezier(arg0#, arg1#, arg2#, arg3#, arg4#, arg5#, arg6#, arg7#)
    Local local0.bezier
    local0 = (New bezier)
    local0\px[$00] = arg0
    local0\pz[$00] = arg1
    local0\px[$01] = arg4
    local0\pz[$01] = arg5
    local0\px[$02] = arg2
    local0\pz[$02] = arg3
    local0\px[$03] = arg6
    local0\pz[$03] = arg7
    bezieraddto(local0)
    bezierconnect()
    Return local0
    Return Null
End Function

Function bezierselect.bezier(arg0%, arg1%, arg2%)
    Local local0.bezier
    Local local1%
    Local local2%
    For local0 = Each bezier
        For local1 = $00 To $03 Step $01
            Select local1
            Case 2,3
                EntityColor local0\h[local1], 0, 0, 255
            Default
                EntityColor local0\h[local1], 255, 0, 0
            End Select
        Next
        For local1 = 0 To 1
            EntityColor local0\hl[local1], 0, 0, 255
        Next
    Next
    local2 = camerapick(arg0, (Float arg1), (Float arg2))
    For local0 = Each bezier
        For local1 = $00 To $03 Step $01
            If (local2 = local0\h[local1]) Then
                curbezierpoint = local1
                entitycolor(local0\h[local1], 255, 255, 255)
                If local1 > 1 Then
                    entitycolor(local0\hl[local1-2], 255, 255, 255)
                EndIf
                Return local0
            EndIf
        Next
    Next
    Return Null
End Function

Function bezierupdate%(arg0.bezier, arg1.bezier)
    Local local0%
    For local0 = $00 To $03 Step $01
        positionentity(arg0\h[local0], arg0\px[local0], arg0\py[local0] + 2, arg0\pz[local0], $00)
    Next
    updateline(arg0\hl[0], arg0\h[2], arg0\px[0], arg0\py[0] + 2, arg0\pz[0], arg0\px[2], arg0\py[2] + 2, arg0\pz[2])
    updateline(arg0\hl[1], arg0\h[3], arg0\px[1], arg0\py[1] + 2, arg0\pz[1], arg0\px[3], arg0\py[3] + 2, arg0\pz[3])
    Return $00
End Function
