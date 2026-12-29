.class public final LNo0;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LPo0;

.field public h:I


# direct methods
.method public constructor <init>(LPo0;LAF;)V
    .locals 0

    iput-object p1, p0, LNo0;->g:LPo0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LNo0;->f:Ljava/lang/Object;

    iget p1, p0, LNo0;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LNo0;->h:I

    iget-object p1, p0, LNo0;->g:LPo0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LPo0;->c(Ljava/lang/String;Landroid/net/Network;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
