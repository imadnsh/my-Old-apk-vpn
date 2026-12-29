.class public final Lcom/horcrux/svg/m;
.super Lcom/horcrux/svg/g;
.source "SourceFile"


# instance fields
.field public f:LCK1;

.field public g:LCK1;

.field public h:LCK1;

.field public i:LCK1;

.field public j:I

.field public k:I


# virtual methods
.method public final saveDefinition()V
    .locals 2

    iget-object v0, p0, Lcom/horcrux/svg/VirtualView;->mName:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/horcrux/svg/VirtualView;->getSvgView()Lcom/horcrux/svg/SvgView;

    move-result-object v0

    iget-object v1, p0, Lcom/horcrux/svg/VirtualView;->mName:Ljava/lang/String;

    invoke-virtual {v0, p0, v1}, Lcom/horcrux/svg/SvgView;->defineMask(Lcom/horcrux/svg/VirtualView;Ljava/lang/String;)V

    :cond_0
    return-void
.end method
