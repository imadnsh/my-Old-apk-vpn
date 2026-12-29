.class public final LjW;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LWV;

.field public g:LpW;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LnW;

.field public j:I


# direct methods
.method public constructor <init>(LnW;LAF;)V
    .locals 0

    iput-object p1, p0, LjW;->i:LnW;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LjW;->h:Ljava/lang/Object;

    iget p1, p0, LjW;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LjW;->j:I

    iget-object p1, p0, LjW;->i:LnW;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, LnW;->v0(LnW;LWV;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
