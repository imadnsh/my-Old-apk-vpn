.class public final LSU1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Lj41;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LVU1;

.field public j:I


# direct methods
.method public constructor <init>(LVU1;LAF;)V
    .locals 0

    iput-object p1, p0, LSU1;->i:LVU1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LSU1;->h:Ljava/lang/Object;

    iget p1, p0, LSU1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LSU1;->j:I

    iget-object p1, p0, LSU1;->i:LVU1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LVU1;->b(Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
