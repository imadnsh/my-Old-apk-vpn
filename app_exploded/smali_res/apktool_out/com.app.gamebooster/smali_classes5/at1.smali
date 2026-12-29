.class public final Lat1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LVc2;

.field public final b:[Z

.field public final c:[Z

.field public final d:[Z


# direct methods
.method public constructor <init>(LVc2;[Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lat1;->a:LVc2;

    iput-object p2, p0, Lat1;->b:[Z

    iget p1, p1, LVc2;->a:I

    new-array p2, p1, [Z

    iput-object p2, p0, Lat1;->c:[Z

    new-array p1, p1, [Z

    iput-object p1, p0, Lat1;->d:[Z

    return-void
.end method
