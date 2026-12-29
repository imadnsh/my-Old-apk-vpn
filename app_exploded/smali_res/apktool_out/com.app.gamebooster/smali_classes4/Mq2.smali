.class public final LMq2;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/String;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LNq2;

.field public i:I


# direct methods
.method public constructor <init>(LNq2;LAF;)V
    .locals 0

    iput-object p1, p0, LMq2;->h:LNq2;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LMq2;->g:Ljava/lang/Object;

    iget p1, p0, LMq2;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LMq2;->i:I

    iget-object p1, p0, LMq2;->h:LNq2;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LNq2;->i(Ljava/lang/String;Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
