Function trackupdate%()
    Local local0.bezier
    Local local1%
    Local local2%
    trackdelete()
    tracknew(trackbrush, trackbrushwall, trackwidth, trackheight, tracksec, tracklighttype, tracklightsec)
    EntityPickMode(track, 0) ; why??
    EntityPickMode(worldterrain, 2)

    ; hide bezier handles from picking (required or else the handles float upwards)
    For local0 = Each bezier
        For local1 = 0 To 3
            If (local0\h[local1] <> 0) Then HideEntity(local0\h[local1])
        Next
    Next

    ; actually update track
    For local0 = Each bezier
        For local1 = 0 To 3
            If (local0\h[local1] <> 0) Then
                local2 = LinePick(local0\px[local1], 400, local0\pz[local1], 0, -600, 0)
                If (local2 <> 0) Then
                    local0\py[local1] = PickedY()
                    bezierupdate(local0, local0)
                EndIf
            EndIf
        Next
    Next

    ; show handles again
    For local0 = Each bezier
        For local1 = 0 To 3
            If (local0\h[local1] <> 0) Then ShowEntity(local0\h[local1])
        Next
    Next
    EntityPickMode(track, 0)
    Return $00
End Function
