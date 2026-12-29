.class public abstract LRq;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I

.field public static final Companion:LPq;


# instance fields
.field private final intrinsicSize:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LPq;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LRq;->Companion:LPq;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v0, p0, LRq;->intrinsicSize:J

    return-void
.end method


# virtual methods
.method public abstract applyTo-Pq9zytI(JLfl1;F)V
.end method

.method public getIntrinsicSize-NH-jbRc()J
    .locals 2

    iget-wide v0, p0, LRq;->intrinsicSize:J

    return-wide v0
.end method
