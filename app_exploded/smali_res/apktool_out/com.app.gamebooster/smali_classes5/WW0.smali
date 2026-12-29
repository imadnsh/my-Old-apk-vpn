.class public final LWW0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:[D

.field public final b:[D

.field public final c:[D

.field public final d:[D

.field public final e:[D


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x4

    new-array v0, v0, [D

    iput-object v0, p0, LWW0;->a:[D

    const/4 v0, 0x3

    new-array v1, v0, [D

    iput-object v1, p0, LWW0;->b:[D

    new-array v1, v0, [D

    iput-object v1, p0, LWW0;->c:[D

    new-array v1, v0, [D

    iput-object v1, p0, LWW0;->d:[D

    new-array v0, v0, [D

    iput-object v0, p0, LWW0;->e:[D

    return-void
.end method
