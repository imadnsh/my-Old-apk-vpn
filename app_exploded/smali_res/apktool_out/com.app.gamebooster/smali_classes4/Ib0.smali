.class public abstract LIb0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LnO;

.field public static final b:Lcg0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LnO;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LIb0;->a:LnO;

    new-instance v0, Lcg0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LIb0;->b:Lcg0;

    return-void
.end method
