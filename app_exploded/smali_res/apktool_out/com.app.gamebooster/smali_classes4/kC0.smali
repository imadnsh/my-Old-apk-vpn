.class public abstract LkC0;
.super LOB0;
.source "SourceFile"


# annotations
.annotation runtime LGQ1;
    with = LoC0;
.end annotation


# static fields
.field public static final Companion:LjC0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LjC0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LkC0;->Companion:LjC0;

    return-void
.end method


# virtual methods
.method public abstract a()Ljava/lang/String;
.end method

.method public abstract b()Z
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, LkC0;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
