.class public final LiW;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LnW;

.field public h:I


# direct methods
.method public constructor <init>(LnW;LAF;)V
    .locals 0

    iput-object p1, p0, LiW;->g:LnW;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LiW;->f:Ljava/lang/Object;

    iget p1, p0, LiW;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LiW;->h:I

    iget-object p1, p0, LiW;->g:LnW;

    invoke-static {p1, p0}, LnW;->u0(LnW;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
