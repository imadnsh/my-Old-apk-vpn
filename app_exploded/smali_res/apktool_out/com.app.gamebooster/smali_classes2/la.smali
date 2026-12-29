.class public final Lla;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Loa;

.field public h:I


# direct methods
.method public constructor <init>(Loa;LAF;)V
    .locals 0

    iput-object p1, p0, Lla;->g:Loa;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lla;->f:Ljava/lang/Object;

    iget p1, p0, Lla;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lla;->h:I

    iget-object p1, p0, Lla;->g:Loa;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Loa;->a(LfN0;LAF;)V

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method
