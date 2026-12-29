.class public final Lvh0;
.super Landroid/content/ContextWrapper;
.source "SourceFile"


# static fields
.field public static final k:Leg0;


# instance fields
.field public final a:LtK0;

.field public final b:Lvy2;

.field public final c:LTA1;

.field public final d:LU81;

.field public final e:Ljava/util/List;

.field public final f:Lbi;

.field public final g:LS00;

.field public final h:LAh0;

.field public final i:I

.field public j:LxH1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Leg0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sget-object v1, Lb91;->a:La91;

    iput-object v1, v0, Leg0;->a:La91;

    sput-object v0, Lvh0;->k:Leg0;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LtK0;LiV1;LTA1;LU81;Lbi;Ljava/util/List;LS00;LAh0;)V
    .locals 0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lvh0;->a:LtK0;

    iput-object p4, p0, Lvh0;->c:LTA1;

    iput-object p5, p0, Lvh0;->d:LU81;

    iput-object p7, p0, Lvh0;->e:Ljava/util/List;

    iput-object p6, p0, Lvh0;->f:Lbi;

    iput-object p8, p0, Lvh0;->g:LS00;

    iput-object p9, p0, Lvh0;->h:LAh0;

    const/4 p1, 0x4

    iput p1, p0, Lvh0;->i:I

    new-instance p1, Lvy2;

    invoke-direct {p1, p3}, Lvy2;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lvh0;->b:Lvy2;

    return-void
.end method


# virtual methods
.method public final a()LfG1;
    .locals 1

    iget-object v0, p0, Lvh0;->b:Lvy2;

    invoke-virtual {v0}, Lvy2;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LfG1;

    return-object v0
.end method
