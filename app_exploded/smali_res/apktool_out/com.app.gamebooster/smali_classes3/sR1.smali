.class public final LsR1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:LP32;

.field public h:Lj41;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LwR1;

.field public k:I


# direct methods
.method public constructor <init>(LwR1;LAF;)V
    .locals 0

    iput-object p1, p0, LsR1;->j:LwR1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LsR1;->i:Ljava/lang/Object;

    iget p1, p0, LsR1;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LsR1;->k:I

    iget-object p1, p0, LsR1;->j:LwR1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LwR1;->a(Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
