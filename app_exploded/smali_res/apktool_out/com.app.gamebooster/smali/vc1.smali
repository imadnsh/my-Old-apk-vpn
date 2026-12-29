.class public final Lvc1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:Lvc1;

.field public static final b:Lgz2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lvc1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lvc1;->a:Lvc1;

    new-instance v0, Lgz2;

    sget-object v1, Lt00;->a:Lt00;

    invoke-direct {v0, v1}, Lgz2;-><init>(Ljava/util/Map;)V

    sput-object v0, Lvc1;->b:Lgz2;

    return-void
.end method
