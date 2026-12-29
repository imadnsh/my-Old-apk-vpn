.class public abstract LRT0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lx31;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lx31;-><init>(I)V

    new-array v0, v1, [J

    sput-object v0, LRT0;->a:[J

    return-void
.end method
