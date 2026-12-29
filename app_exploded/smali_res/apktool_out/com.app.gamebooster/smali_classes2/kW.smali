.class public final LkW;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LXV;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LnW;

.field public i:I


# direct methods
.method public constructor <init>(LnW;LAF;)V
    .locals 0

    iput-object p1, p0, LkW;->h:LnW;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LkW;->g:Ljava/lang/Object;

    iget p1, p0, LkW;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LkW;->i:I

    iget-object p1, p0, LkW;->h:LnW;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, LnW;->w0(LnW;LXV;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
