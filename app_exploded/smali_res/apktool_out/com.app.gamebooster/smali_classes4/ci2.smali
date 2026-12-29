.class public final Lci2;
.super Ldi2;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lei2;

.field public final d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lei2;ILjava/lang/Object;I)V
    .locals 0

    iput p4, p0, Lci2;->b:I

    iput-object p1, p0, Lci2;->c:Lei2;

    invoke-direct {p0, p2}, Ldi2;-><init>(I)V

    iput-object p3, p0, Lci2;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final execute()V
    .locals 3

    iget v0, p0, Lci2;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lci2;->c:Lei2;

    iget-object v0, v0, Lei2;->b:LN61;

    iget-object v1, p0, Lci2;->d:Ljava/lang/Object;

    check-cast v1, LFC1;

    iget v2, p0, Ldi2;->a:I

    invoke-virtual {v0, v2, v1}, LN61;->updateViewExtraData(ILjava/lang/Object;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lci2;->c:Lei2;

    iget-object v0, v0, Lei2;->b:LN61;

    iget-object v1, p0, Lci2;->d:Ljava/lang/Object;

    check-cast v1, LiC1;

    iget v2, p0, Ldi2;->a:I

    invoke-virtual {v0, v2, v1}, LN61;->updateProperties(ILiC1;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
