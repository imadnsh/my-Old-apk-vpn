.class public final LtT1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LuT1;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LuT1;

.field public i:I


# direct methods
.method public constructor <init>(LuT1;LAF;)V
    .locals 0

    iput-object p1, p0, LtT1;->h:LuT1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LtT1;->g:Ljava/lang/Object;

    iget p1, p0, LtT1;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LtT1;->i:I

    iget-object p1, p0, LtT1;->h:LuT1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LuT1;->shouldMigrate(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
