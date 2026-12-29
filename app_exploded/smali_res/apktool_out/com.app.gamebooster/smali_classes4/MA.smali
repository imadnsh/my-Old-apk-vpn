.class public abstract LMA;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LKA;

.field public static final b:LLA;

.field public static final c:LLA;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LKA;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LMA;->a:LKA;

    new-instance v0, LLA;

    const/4 v1, -0x1

    invoke-direct {v0, v1}, LLA;-><init>(I)V

    sput-object v0, LMA;->b:LLA;

    new-instance v0, LLA;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LLA;-><init>(I)V

    sput-object v0, LMA;->c:LLA;

    return-void
.end method


# virtual methods
.method public abstract a(II)LMA;
.end method

.method public abstract b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;
.end method

.method public abstract c(ZZ)LMA;
.end method

.method public abstract d(ZZ)LMA;
.end method

.method public abstract e()I
.end method
