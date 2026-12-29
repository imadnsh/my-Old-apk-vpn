.class public final LQg;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Landroid/content/Context;

.field public h:LIZ;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LVg;

.field public k:I


# direct methods
.method public constructor <init>(LVg;LAF;)V
    .locals 0

    iput-object p1, p0, LQg;->j:LVg;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LQg;->i:Ljava/lang/Object;

    iget p1, p0, LQg;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LQg;->k:I

    iget-object p1, p0, LQg;->j:LVg;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LVg;->b(Landroid/content/Context;LIZ;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
