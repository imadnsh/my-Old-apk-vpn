.class public final LBm2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:LBm2;


# instance fields
.field public final a:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LBm2;

    sget-object v1, Ls00;->a:Ls00;

    invoke-direct {v0, v1}, LBm2;-><init>(Ljava/util/List;)V

    sput-object v0, LBm2;->b:LBm2;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBm2;->a:Ljava/util/List;

    return-void
.end method
