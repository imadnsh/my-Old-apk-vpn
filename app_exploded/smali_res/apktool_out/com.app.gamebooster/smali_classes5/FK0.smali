.class public final LFK0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LZ31;

.field public g:LP32;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LHK0;

.field public j:I


# direct methods
.method public constructor <init>(LHK0;LAF;)V
    .locals 0

    iput-object p1, p0, LFK0;->i:LHK0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LFK0;->h:Ljava/lang/Object;

    iget p1, p0, LFK0;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LFK0;->j:I

    iget-object p1, p0, LFK0;->i:LHK0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LHK0;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
